-- V1__init_schema.sql
-- Initial database schema for Vehicle Traffic Analytics Platform

-- Users & Authentication
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    phone VARCHAR(20),
    avatar_url VARCHAR(500),
    gender VARCHAR(10),
    is_active BOOLEAN NOT NULL DEFAULT true,
    is_account_locked BOOLEAN NOT NULL DEFAULT false,
    failed_login_attempts INTEGER NOT NULL DEFAULT 0,
    last_login_at TIMESTAMP,
    last_login_ip VARCHAR(45),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

CREATE TABLE permissions (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

CREATE TABLE user_roles (
    user_id BIGINT NOT NULL REFERENCES users(id),
    role_id BIGINT NOT NULL REFERENCES roles(id),
    PRIMARY KEY (user_id, role_id)
);

CREATE TABLE role_permissions (
    role_id BIGINT NOT NULL REFERENCES roles(id),
    permission_id BIGINT NOT NULL REFERENCES permissions(id),
    PRIMARY KEY (role_id, permission_id)
);

CREATE TABLE refresh_tokens (
    id BIGSERIAL PRIMARY KEY,
    token VARCHAR(500) NOT NULL UNIQUE,
    user_id BIGINT NOT NULL REFERENCES users(id),
    expires_at TIMESTAMP NOT NULL,
    is_revoked BOOLEAN NOT NULL DEFAULT false,
    device_info VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

CREATE TABLE password_reset_tokens (
    id BIGSERIAL PRIMARY KEY,
    token VARCHAR(500) NOT NULL UNIQUE,
    user_id BIGINT NOT NULL REFERENCES users(id),
    expires_at TIMESTAMP NOT NULL,
    is_used BOOLEAN NOT NULL DEFAULT false,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Cameras
CREATE TABLE cameras (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    location VARCHAR(255),
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION,
    type VARCHAR(20) NOT NULL,
    url VARCHAR(500),
    username VARCHAR(100),
    password VARCHAR(100),
    status VARCHAR(20) NOT NULL DEFAULT 'OFFLINE',
    speed_limit INTEGER,
    direction VARCHAR(20),
    lane_count INTEGER,
    last_heartbeat_at TIMESTAMP,
    is_active BOOLEAN NOT NULL DEFAULT true,
    rtsp_url VARCHAR(500),
    stream_url VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Vehicles
CREATE TABLE vehicles (
    id BIGSERIAL PRIMARY KEY,
    plate_number VARCHAR(50),
    type VARCHAR(30) NOT NULL,
    brand VARCHAR(50),
    model VARCHAR(50),
    color VARCHAR(30),
    year INTEGER,
    country VARCHAR(50),
    state VARCHAR(50),
    confidence DOUBLE PRECISION,
    first_seen_at TIMESTAMP,
    last_seen_at TIMESTAMP,
    total_detections BIGINT DEFAULT 0,
    image_url VARCHAR(500),
    is_blacklisted BOOLEAN NOT NULL DEFAULT false,
    is_unauthorized BOOLEAN NOT NULL DEFAULT false,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Vehicle Detections
CREATE TABLE vehicle_detections (
    id BIGSERIAL PRIMARY KEY,
    vehicle_id BIGINT NOT NULL REFERENCES vehicles(id),
    camera_id BIGINT NOT NULL REFERENCES cameras(id),
    tracking_id VARCHAR(100),
    confidence DOUBLE PRECISION NOT NULL,
    speed DOUBLE PRECISION,
    lane VARCHAR(20),
    direction VARCHAR(20),
    gps_latitude DOUBLE PRECISION,
    gps_longitude DOUBLE PRECISION,
    detected_at TIMESTAMP NOT NULL,
    image_url VARCHAR(500),
    plate_image_url VARCHAR(500),
    plate_number VARCHAR(50),
    plate_confidence DOUBLE PRECISION,
    bounding_box VARCHAR(255),
    is_processed BOOLEAN NOT NULL DEFAULT false,
    status VARCHAR(20) NOT NULL DEFAULT 'DETECTED',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Vehicle Tracking
CREATE TABLE vehicle_tracking (
    id BIGSERIAL PRIMARY KEY,
    detection_id BIGINT NOT NULL REFERENCES vehicle_detections(id),
    vehicle_id BIGINT NOT NULL REFERENCES vehicles(id),
    tracking_id VARCHAR(100) NOT NULL,
    entry_time TIMESTAMP,
    exit_time TIMESTAMP,
    duration_seconds BIGINT,
    distance_meters DOUBLE PRECISION,
    average_speed DOUBLE PRECISION,
    maximum_speed DOUBLE PRECISION,
    movement_history JSONB,
    is_active BOOLEAN NOT NULL DEFAULT true,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Vehicle Images
CREATE TABLE vehicle_images (
    id BIGSERIAL PRIMARY KEY,
    vehicle_id BIGINT NOT NULL REFERENCES vehicles(id),
    url VARCHAR(500) NOT NULL,
    image_type VARCHAR(20),
    captured_at TIMESTAMP NOT NULL,
    file_size BIGINT,
    width INTEGER,
    height INTEGER,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Passengers
CREATE TABLE passengers (
    id BIGSERIAL PRIMARY KEY,
    detection_id BIGINT NOT NULL REFERENCES vehicle_detections(id),
    type VARCHAR(20) NOT NULL,
    confidence DOUBLE PRECISION NOT NULL,
    count INTEGER NOT NULL,
    seat_occupancy_percentage DOUBLE PRECISION,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Trips
CREATE TABLE trips (
    id BIGSERIAL PRIMARY KEY,
    vehicle_id BIGINT NOT NULL REFERENCES vehicles(id),
    camera_id BIGINT NOT NULL REFERENCES cameras(id),
    driver_name VARCHAR(100),
    source VARCHAR(255),
    destination VARCHAR(255),
    distance_km DOUBLE PRECISION,
    start_time TIMESTAMP,
    expected_arrival_time TIMESTAMP,
    actual_arrival_time TIMESTAMP,
    duration_minutes BIGINT,
    passenger_count INTEGER,
    status VARCHAR(20) NOT NULL DEFAULT 'SCHEDULED',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Alerts
CREATE TABLE alerts (
    id BIGSERIAL PRIMARY KEY,
    type VARCHAR(30) NOT NULL,
    severity VARCHAR(10) NOT NULL,
    vehicle_id BIGINT REFERENCES vehicles(id),
    camera_id BIGINT REFERENCES cameras(id),
    detection_id BIGINT REFERENCES vehicle_detections(id),
    message VARCHAR(500) NOT NULL,
    details JSONB,
    is_acknowledged BOOLEAN NOT NULL DEFAULT false,
    acknowledged_by BIGINT REFERENCES users(id),
    acknowledged_at TIMESTAMP,
    resolved_at TIMESTAMP,
    occurred_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Speed Records
CREATE TABLE speed_records (
    id BIGSERIAL PRIMARY KEY,
    vehicle_id BIGINT NOT NULL REFERENCES vehicles(id),
    detection_id BIGINT REFERENCES vehicle_detections(id),
    current_speed DOUBLE PRECISION,
    average_speed DOUBLE PRECISION,
    maximum_speed DOUBLE PRECISION,
    speed_limit INTEGER,
    is_overspeed BOOLEAN NOT NULL DEFAULT false,
    recorded_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Brand Recognition
CREATE TABLE brand_recognition (
    id BIGSERIAL PRIMARY KEY,
    detection_id BIGINT NOT NULL REFERENCES vehicle_detections(id),
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50),
    confidence DOUBLE PRECISION NOT NULL,
    method VARCHAR(50),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Audit Logs
CREATE TABLE audit_logs (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT REFERENCES users(id),
    action VARCHAR(100) NOT NULL,
    resource VARCHAR(100) NOT NULL,
    resource_id BIGINT,
    details JSONB,
    ip_address VARCHAR(45),
    user_agent VARCHAR(500),
    status VARCHAR(20),
    duration_ms BIGINT,
    occurred_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Reports
CREATE TABLE reports (
    id BIGSERIAL PRIMARY KEY,
    type VARCHAR(20) NOT NULL,
    name VARCHAR(255) NOT NULL,
    format VARCHAR(10) NOT NULL,
    parameters JSONB,
    generated_by BIGINT NOT NULL REFERENCES users(id),
    generated_at TIMESTAMP NOT NULL,
    file_url VARCHAR(500),
    file_size BIGINT,
    status VARCHAR(20),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- AI Detection History
CREATE TABLE ai_detection_history (
    id BIGSERIAL PRIMARY KEY,
    detection_id BIGINT NOT NULL REFERENCES vehicle_detections(id),
    raw_response JSONB,
    processing_time_ms BIGINT,
    model_version VARCHAR(50),
    confidence DOUBLE PRECISION,
    detected_objects JSONB,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- Notifications
CREATE TABLE notifications (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id),
    type VARCHAR(20) NOT NULL,
    title VARCHAR(255) NOT NULL,
    message VARCHAR(1000) NOT NULL,
    data JSONB,
    is_read BOOLEAN NOT NULL DEFAULT false,
    read_at TIMESTAMP,
    sent_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);

-- System Settings
CREATE TABLE system_settings (
    id BIGSERIAL PRIMARY KEY,
    setting_key VARCHAR(100) NOT NULL UNIQUE,
    setting_value TEXT,
    type VARCHAR(50),
    description VARCHAR(500),
    is_encrypted BOOLEAN NOT NULL DEFAULT false,
    updated_by BIGINT REFERENCES users(id),
    updated_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(50),
    updated_by_user VARCHAR(50),
    is_deleted BOOLEAN NOT NULL DEFAULT false
);
