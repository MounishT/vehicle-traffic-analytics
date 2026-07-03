-- V3__create_indexes.sql
-- Performance indexes for Vehicle Traffic Analytics Platform

-- Users
CREATE INDEX idx_users_username ON users(username);
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_is_active ON users(is_active);
CREATE INDEX idx_users_is_account_locked ON users(is_account_locked);

-- Refresh Tokens
CREATE INDEX idx_refresh_tokens_token ON refresh_tokens(token);
CREATE INDEX idx_refresh_tokens_user_id ON refresh_tokens(user_id);
CREATE INDEX idx_refresh_tokens_expires_at ON refresh_tokens(expires_at);

-- Password Reset Tokens
CREATE INDEX idx_password_reset_tokens_token ON password_reset_tokens(token);
CREATE INDEX idx_password_reset_tokens_user_id ON password_reset_tokens(user_id);

-- Vehicles
CREATE INDEX idx_vehicles_plate_number ON vehicles(plate_number);
CREATE INDEX idx_vehicles_type ON vehicles(type);
CREATE INDEX idx_vehicles_brand ON vehicles(brand);
CREATE INDEX idx_vehicles_color ON vehicles(color);
CREATE INDEX idx_vehicles_last_seen_at ON vehicles(last_seen_at);
CREATE INDEX idx_vehicles_is_blacklisted ON vehicles(is_blacklisted);
CREATE INDEX idx_vehicles_is_unauthorized ON vehicles(is_unauthorized);

-- Vehicle Detections
CREATE INDEX idx_vehicle_detections_vehicle_id ON vehicle_detections(vehicle_id);
CREATE INDEX idx_vehicle_detections_camera_id ON vehicle_detections(camera_id);
CREATE INDEX idx_vehicle_detections_tracking_id ON vehicle_detections(tracking_id);
CREATE INDEX idx_vehicle_detections_detected_at ON vehicle_detections(detected_at);
CREATE INDEX idx_vehicle_detections_plate_number ON vehicle_detections(plate_number);
CREATE INDEX idx_vehicle_detections_status ON vehicle_detections(status);
CREATE INDEX idx_vehicle_detections_speed ON vehicle_detections(speed);

-- Vehicle Tracking
CREATE INDEX idx_vehicle_tracking_vehicle_id ON vehicle_tracking(vehicle_id);
CREATE INDEX idx_vehicle_tracking_tracking_id ON vehicle_tracking(tracking_id);
CREATE INDEX idx_vehicle_tracking_is_active ON vehicle_tracking(is_active);
CREATE INDEX idx_vehicle_tracking_entry_time ON vehicle_tracking(entry_time);

-- Trips
CREATE INDEX idx_trips_vehicle_id ON trips(vehicle_id);
CREATE INDEX idx_trips_camera_id ON trips(camera_id);
CREATE INDEX idx_trips_status ON trips(status);
CREATE INDEX idx_trips_start_time ON trips(start_time);

-- Alerts
CREATE INDEX idx_alerts_type ON alerts(type);
CREATE INDEX idx_alerts_severity ON alerts(severity);
CREATE INDEX idx_alerts_is_acknowledged ON alerts(is_acknowledged);
CREATE INDEX idx_alerts_occurred_at ON alerts(occurred_at);
CREATE INDEX idx_alerts_vehicle_id ON alerts(vehicle_id);
CREATE INDEX idx_alerts_camera_id ON alerts(camera_id);

-- Speed Records
CREATE INDEX idx_speed_records_vehicle_id ON speed_records(vehicle_id);
CREATE INDEX idx_speed_records_is_overspeed ON speed_records(is_overspeed);
CREATE INDEX idx_speed_records_recorded_at ON speed_records(recorded_at);

-- Audit Logs
CREATE INDEX idx_audit_logs_user_id ON audit_logs(user_id);
CREATE INDEX idx_audit_logs_action ON audit_logs(action);
CREATE INDEX idx_audit_logs_resource ON audit_logs(resource);
CREATE INDEX idx_audit_logs_occurred_at ON audit_logs(occurred_at);

-- Notifications
CREATE INDEX idx_notifications_user_id ON notifications(user_id);
CREATE INDEX idx_notifications_is_read ON notifications(is_read);
CREATE INDEX idx_notifications_sent_at ON notifications(sent_at);

-- Brand Recognition
CREATE INDEX idx_brand_recognition_detection_id ON brand_recognition(detection_id);
CREATE INDEX idx_brand_recognition_brand ON brand_recognition(brand);

-- Cameras
CREATE INDEX idx_cameras_status ON cameras(status);
CREATE INDEX idx_cameras_is_active ON cameras(is_active);
CREATE INDEX idx_cameras_location ON cameras(location);

-- Vehicle Images
CREATE INDEX idx_vehicle_images_vehicle_id ON vehicle_images(vehicle_id);

-- Passengers
CREATE INDEX idx_passengers_detection_id ON passengers(detection_id);

-- Reports
CREATE INDEX idx_reports_generated_by ON reports(generated_by);
CREATE INDEX idx_reports_type ON reports(type);

-- AI Detection History
CREATE INDEX idx_ai_detection_history_detection_id ON ai_detection_history(detection_id);
