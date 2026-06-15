-- 2.0
CREATE TABLE IF NOT EXISTS t_uav (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    uav_code VARCHAR(64) NOT NULL,
    model VARCHAR(128),
    manufacturer VARCHAR(128),
    max_payload DECIMAL(10, 2),
    max_altitude DECIMAL(10, 2),
    max_flight_time INT,
    status VARCHAR(32),
    remark VARCHAR(512),
    ai_generated VARCHAR(1024),
    deleted TINYINT DEFAULT 0,
    create_time TIMESTAMP NULL,
    update_time TIMESTAMP NULL,
    UNIQUE KEY uk_uav_code_active (uav_code, deleted)
);
