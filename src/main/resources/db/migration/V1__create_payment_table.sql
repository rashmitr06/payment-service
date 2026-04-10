CREATE TABLE IF NOT EXISTS payments (
  id BIGSERIAL PRIMARY KEY,
  payment_reference VARCHAR(64) NOT NULL UNIQUE,
  claim_number VARCHAR(128) NOT NULL,
  amount NUMERIC(19,2) NOT NULL,
  payment_status VARCHAR(32) NOT NULL,
  payment_date TIMESTAMP WITH TIME ZONE NOT NULL,
  remarks TEXT
);
