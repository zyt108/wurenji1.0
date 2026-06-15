-- 2.0
CREATE TABLE IF NOT EXISTS t_uav (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    uav_code VARCHAR(64) NOT NULL,
    model VARCHAR(128),
    manufacturer VARCHAR(128),
    max_payload DECIMAL(10, 2),
    max_altitude DECIMAL(10, 2),
    max_flight_time INTEGER,
    status VARCHAR(32),
    remark VARCHAR(512),
    ai_generated VARCHAR(1024),
    deleted INTEGER DEFAULT 0,
    create_time TIMESTAMP,
    update_time TIMESTAMP
);
