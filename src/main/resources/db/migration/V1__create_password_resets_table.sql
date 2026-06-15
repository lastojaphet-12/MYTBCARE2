CREATE TABLE IF NOT EXISTS password_resets (
  token uuid PRIMARY KEY,
  username varchar(255) NOT NULL,
  expires_at timestamp without time zone NOT NULL
);
