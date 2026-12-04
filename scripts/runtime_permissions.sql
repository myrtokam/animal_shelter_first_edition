
-- Clinical modules
GRANT SELECT, INSERT, UPDATE ON ocp.`animals` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`people` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`appointments` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`medical_records` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`examinations` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`diagnoses` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`diagnostics` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`medications` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`prescriptions` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`treatments` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`vaccinations` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`deworming` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`surgeries` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`hospitalization` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`allergies` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`quarantine` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`observations` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`health_alerts` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`referrals` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`dietary_requirements` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`sterilizations` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`imaging` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`follow_ups` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`medication_administration` TO 'ocp'@'%';
GRANT SELECT, INSERT, UPDATE ON ocp.`vital_signs` TO 'ocp'@'%';

-- Identity management
GRANT SELECT, INSERT ON ocp.users TO 'ocp'@'%';
GRANT UPDATE (role, active) ON ocp.users TO 'ocp'@'%';
GRANT SELECT, INSERT ON ocp.organizations TO 'ocp'@'%';
GRANT UPDATE (id) ON ocp.organizations TO 'ocp'@'%';

-- Record allocation
GRANT SELECT, INSERT ON ocp.record_ids TO 'ocp'@'%';

-- Append-only audit permissions
GRANT SELECT, INSERT ON ocp.audit TO 'ocp'@'%';

REVOKE ALL PRIVILEGES ON ocp.* FROM 'ocp'@'%';

SHOW GRANTS FOR 'ocp'@'%';
