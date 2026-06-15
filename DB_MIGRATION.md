# DB Migration Guide — fix UUID column types

Follow these steps to safely convert columns to `uuid` and avoid the Postgres cast error.

1) Backup the database (run locally):

```bash
pg_dump -U laston -h localhost -Fc medmonitor_db > medmonitor_db.backup
```

2) Inspect current column types in `psql`:

```sql
SELECT column_name, data_type FROM information_schema.columns WHERE table_name='providers';
SELECT column_name, data_type FROM information_schema.columns WHERE table_name='prescriptions';
SELECT column_name, data_type FROM information_schema.columns WHERE table_name='patient_provider_assignments';
```

3) Convert columns that are currently `text`/`varchar` to `uuid` using explicit casts.
Run only the ALTER statements that match your inspection results.

```sql
-- providers
ALTER TABLE providers ALTER COLUMN provider_id TYPE uuid USING provider_id::uuid;
ALTER TABLE providers ALTER COLUMN user_id TYPE uuid USING user_id::uuid;

-- prescriptions
ALTER TABLE prescriptions ALTER COLUMN provider_id TYPE uuid USING provider_id::uuid;
ALTER TABLE prescriptions ALTER COLUMN patient_id TYPE uuid USING patient_id::uuid;
ALTER TABLE prescriptions ALTER COLUMN medication_id TYPE uuid USING medication_id::uuid;

-- patient_provider_assignments
ALTER TABLE patient_provider_assignments ALTER COLUMN assignment_id TYPE uuid USING assignment_id::uuid;
ALTER TABLE patient_provider_assignments ALTER COLUMN provider_id TYPE uuid USING provider_id::uuid;
```

4) If any ALTER fails due to invalid UUID text, identify rows with bad values first and fix or delete them:

```sql
SELECT * FROM providers WHERE provider_id IS NOT NULL AND provider_id::text !~ '^[0-9a-fA-F-]{36}$';
```

5) After running ALTERs, start the application. Keep `spring.jpa.hibernate.ddl-auto=validate` in `application.properties` to prevent Hibernate from altering types. If everything is fine, consider adding a Flyway migration file under `src/main/resources/db/migration` so schema changes are tracked.

6) Optional: Example Flyway filename: `V1__convert_provider_id_to_uuid.sql` containing the ALTER statements.

If you want, I can prepare a Flyway migration file for you or craft a ready-to-run SQL script. I cannot run these SQL commands without DB access — run them locally or on your DB server.
