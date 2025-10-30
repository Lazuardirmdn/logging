CREATE SCHEMA IF NOT EXISTS logging;

CREATE TABLE IF NOT EXISTS activity_log (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    trace_id VARCHAR(50) NOT NULL,
    http_method VARCHAR(50) NOT NULL,
    endpoint VARCHAR(100) NOT NULL,
    request_payload TEXT,
    response_payload TEXT,
    status_transaction VARCHAR(30),
    error_message VARCHAR(30),
    actor VARCHAR(30),
    date_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);