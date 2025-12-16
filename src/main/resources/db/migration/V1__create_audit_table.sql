-- Create audit table
CREATE TABLE audit (
    id BIGSERIAL PRIMARY KEY,
    entity_name VARCHAR(255) NOT NULL,
    entity_id VARCHAR(255) NOT NULL,
    action VARCHAR(50) NOT NULL,
    performed_by VARCHAR(255),
    performed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    old_value TEXT,
    new_value TEXT,
    ip_address VARCHAR(45),
    user_agent TEXT
);

-- Create indexes for common queries
CREATE INDEX idx_audit_entity_name ON audit(entity_name);
CREATE INDEX idx_audit_entity_id ON audit(entity_id);
CREATE INDEX idx_audit_performed_at ON audit(performed_at DESC);
CREATE INDEX idx_audit_performed_by ON audit(performed_by);
