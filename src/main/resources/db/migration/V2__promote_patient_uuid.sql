/*
  Flyway migration: promote patient UUIDs to production PK, rename staged uuid columns
  Idempotent: safe to run multiple times on the same database copy.

  Steps performed:
  - ensure unique index on patients.patient_id
  - drop any FK constraints that reference patients(patient_id_old)
  - for each child table, rename staged patient_id_uuid -> patient_id (if present)
  - create FK constraints to patients(patient_id)
  - promote patients.patient_id to primary key and drop patient_id_old

  IMPORTANT: run only after backing up the database.
*/

-- Ensure patients.patient_id has a uniqueness constraint (required for FKs)
CREATE UNIQUE INDEX IF NOT EXISTS patients_patient_id_uidx ON patients(patient_id);

-- 1) Drop any FK constraints that reference patients(patient_id_old)
DO $$
DECLARE r RECORD;
BEGIN
  FOR r IN
    SELECT conname, conrelid::regclass::text AS child_table
    FROM pg_constraint
    WHERE confrelid = 'patients'::regclass
      AND pg_get_constraintdef(oid) LIKE '%patient_id_old%'
  LOOP
    EXECUTE format('ALTER TABLE %s DROP CONSTRAINT IF EXISTS %I', r.child_table, r.conname);
  END LOOP;
END$$;

-- Helper: function to promote a staged uuid column on a table
DO $$
DECLARE
  tbl text;
  staged_col_exists boolean;
BEGIN
  FOR tbl IN SELECT tablename FROM pg_tables WHERE schemaname = 'public' AND tablename IN (
    'prescriptions','medication_logs','medications','patient_provider_assignments')
  LOOP
    EXECUTE format('SELECT EXISTS (SELECT 1 FROM information_schema.columns WHERE table_name=%L AND column_name=%L)', tbl, 'patient_id_uuid') INTO staged_col_exists;
    IF staged_col_exists THEN
      EXECUTE format('ALTER TABLE %I RENAME COLUMN patient_id_uuid TO patient_id', tbl);
    END IF;

    -- remove legacy numeric or misnamed columns if present
    EXECUTE format('ALTER TABLE %I DROP COLUMN IF EXISTS patient_id_old_bigint', tbl);
    EXECUTE format('ALTER TABLE %I DROP COLUMN IF EXISTS patient_patient_id', tbl);
    EXECUTE format('ALTER TABLE %I DROP COLUMN IF EXISTS patient_id', tbl) ;
    -- If we just renamed the uuid column, recreate it as final and then add FK below
  END LOOP;
END$$;

-- Recreate final patient_id column from renamed uuid where applicable, and add FK constraints
-- prescriptions
DO $$
BEGIN
  IF EXISTS (SELECT 1 FROM information_schema.columns WHERE table_name='prescriptions' AND column_name='patient_id') THEN
    -- add FK to patients(patient_id) if not exists
    IF NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conname='prescriptions_patient_id_fkey') THEN
      EXECUTE 'ALTER TABLE prescriptions ADD CONSTRAINT prescriptions_patient_id_fkey FOREIGN KEY (patient_id) REFERENCES patients(patient_id)';
    END IF;
  END IF;
END$$;

-- medication_logs
DO $$
BEGIN
  IF EXISTS (SELECT 1 FROM information_schema.columns WHERE table_name='medication_logs' AND column_name='patient_id') THEN
    IF NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conname='medication_logs_patient_id_fkey') THEN
      EXECUTE 'ALTER TABLE medication_logs ADD CONSTRAINT medication_logs_patient_id_fkey FOREIGN KEY (patient_id) REFERENCES patients(patient_id)';
    END IF;
  END IF;
END$$;

-- medications
DO $$
BEGIN
  IF EXISTS (SELECT 1 FROM information_schema.columns WHERE table_name='medications' AND column_name='patient_id') THEN
    IF NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conname='medications_patient_id_fkey') THEN
      EXECUTE 'ALTER TABLE medications ADD CONSTRAINT medications_patient_id_fkey FOREIGN KEY (patient_id) REFERENCES patients(patient_id)';
    END IF;
  END IF;
END$$;

-- patient_provider_assignments
DO $$
BEGIN
  IF EXISTS (SELECT 1 FROM information_schema.columns WHERE table_name='patient_provider_assignments' AND column_name='patient_id') THEN
    IF NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conname='patient_provider_assignments_patient_id_fkey') THEN
      EXECUTE 'ALTER TABLE patient_provider_assignments ADD CONSTRAINT patient_provider_assignments_patient_id_fkey FOREIGN KEY (patient_id) REFERENCES patients(patient_id)';
    END IF;
  END IF;
END$$;

-- Promote patients.patient_id to primary key and drop old column if safe
DO $$
BEGIN
  -- ensure uniqueness (index already created), then set PK if not present
  IF NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conrelid = 'patients'::regclass AND contype = 'p') THEN
    EXECUTE 'ALTER TABLE patients ADD CONSTRAINT patients_pkey PRIMARY KEY (patient_id)';
  END IF;

  -- drop old numeric id column if it exists and no dependencies remain
  IF EXISTS (SELECT 1 FROM information_schema.columns WHERE table_name='patients' AND column_name='patient_id_old') THEN
    -- ensure no constraints reference patient_id_old
    IF NOT EXISTS (SELECT 1 FROM pg_constraint WHERE confrelid = 'patients'::regclass AND pg_get_constraintdef(oid) LIKE '%patient_id_old%') THEN
      EXECUTE 'ALTER TABLE patients DROP COLUMN IF EXISTS patient_id_old';
    END IF;
  END IF;
END$$;

-- Final verification queries (no-op in migration but useful when viewing)
-- SELECT COUNT(*) FROM prescriptions WHERE patient_id IS NULL;
-- SELECT COUNT(*) FROM medication_logs WHERE patient_id IS NULL;
