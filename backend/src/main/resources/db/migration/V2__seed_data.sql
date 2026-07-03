-- V2__seed_data.sql
-- Seed data for Vehicle Traffic Analytics Platform

-- Insert Permissions
INSERT INTO permissions (name, description) VALUES
('READ', 'Read access to resources'),
('CREATE', 'Create new resources'),
('UPDATE', 'Update existing resources'),
('DELETE', 'Delete resources'),
('EXPORT', 'Export data and reports'),
('MANAGE_USERS', 'Manage user accounts'),
('MANAGE_CAMERAS', 'Manage camera devices'),
('MANAGE_REPORTS', 'Generate and manage reports'),
('MANAGE_SETTINGS', 'Manage system settings');

-- Insert Roles
INSERT INTO roles (name, description) VALUES
('ADMIN', 'System administrator with full access'),
('SUPERVISOR', 'Supervisor with elevated access'),
('TRAFFIC_OFFICER', 'Traffic officer with operational access'),
('VIEWER', 'Read-only viewer');

-- Assign Permissions to Admin role
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r, permissions p WHERE r.name = 'ADMIN';

-- Assign Permissions to Supervisor role
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r, permissions p
WHERE r.name = 'SUPERVISOR' AND p.name IN ('READ', 'CREATE', 'UPDATE', 'DELETE', 'EXPORT', 'MANAGE_CAMERAS', 'MANAGE_REPORTS');

-- Assign Permissions to Traffic Officer role
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r, permissions p
WHERE r.name = 'TRAFFIC_OFFICER' AND p.name IN ('READ', 'CREATE', 'UPDATE', 'EXPORT');

-- Assign Permissions to Viewer role
INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r, permissions p
WHERE r.name = 'VIEWER' AND p.name = 'READ';

-- Insert Admin User (password: admin123)
INSERT INTO users (username, email, password_hash, first_name, last_name, is_active, is_account_locked)
VALUES ('admin', 'admin@vta.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'System', 'Admin', true, false);

-- Insert Supervisor User (password: supervisor123)
INSERT INTO users (username, email, password_hash, first_name, last_name, is_active, is_account_locked)
VALUES ('supervisor', 'supervisor@vta.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Traffic', 'Supervisor', true, false);

-- Insert Traffic Officer (password: officer123)
INSERT INTO users (username, email, password_hash, first_name, last_name, is_active, is_account_locked)
VALUES ('officer', 'officer@vta.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Traffic', 'Officer', true, false);

-- Insert Viewer (password: viewer123)
INSERT INTO users (username, email, password_hash, first_name, last_name, is_active, is_account_locked)
VALUES ('viewer', 'viewer@vta.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Report', 'Viewer', true, false);

-- Assign Roles to Users
INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r WHERE u.username = 'admin' AND r.name = 'ADMIN';

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r WHERE u.username = 'supervisor' AND r.name = 'SUPERVISOR';

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r WHERE u.username = 'officer' AND r.name = 'TRAFFIC_OFFICER';

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r WHERE u.username = 'viewer' AND r.name = 'VIEWER';

-- Default System Settings
INSERT INTO system_settings (setting_key, setting_value, type, description) VALUES
('speed_limit_default', '60', 'number', 'Default speed limit for all roads (km/h)'),
('detection_confidence_threshold', '0.5', 'number', 'Minimum confidence for AI detections'),
('alert_overspeed_enabled', 'true', 'boolean', 'Enable overspeed alerts'),
('alert_wrong_way_enabled', 'true', 'boolean', 'Enable wrong way alerts'),
('retention_days_detections', '90', 'number', 'Number of days to retain detection data'),
('retention_days_alerts', '90', 'number', 'Number of days to retain alerts'),
('camera_health_check_interval', '30', 'number', 'Camera health check interval (seconds)'),
('ai_service_timeout', '30000', 'number', 'AI service request timeout (ms)'),
('max_vehicles_per_frame', '50', 'number', 'Maximum vehicles to detect per frame'),
('enable_plate_recognition', 'true', 'boolean', 'Enable license plate recognition'),
('enable_brand_recognition', 'true', 'boolean', 'Enable vehicle brand recognition'),
('enable_passenger_detection', 'false', 'boolean', 'Enable passenger detection');

-- Sample Cameras
INSERT INTO cameras (name, location, latitude, longitude, type, status, speed_limit, direction, is_active) VALUES
('Main Gate - North', 'Main Street North Entrance', 40.7128, -74.0060, 'IP', 'ONLINE', 60, 'NORTH', true),
('Main Gate - South', 'Main Street South Entrance', 40.7128, -74.0060, 'IP', 'ONLINE', 60, 'SOUTH', true),
('Highway Junction A', 'Highway 101 Junction A', 40.7282, -73.7949, 'RTSP', 'ONLINE', 80, 'EAST', true),
('Highway Junction B', 'Highway 101 Junction B', 40.7282, -73.7949, 'RTSP', 'ONLINE', 80, 'WEST', true),
('Downtown Intersection', '5th Ave & Main St', 40.7580, -73.9855, 'IP', 'ONLINE', 40, 'ALL', true),
('School Zone', 'Elm Street School Zone', 40.7614, -73.9776, 'USB', 'ONLINE', 25, 'ALL', true),
('Parking Lot A', 'Shopping Mall Parking A', 40.7484, -73.9857, 'IP', 'ONLINE', 15, 'ALL', true),
('Bridge Crossing', 'Brooklyn Bridge', 40.7061, -73.9969, 'RTSP', 'ONLINE', 50, 'BOTH', true);
