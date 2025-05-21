-- Table Definition
CREATE TABLE IF NOT EXISTS public.group_details (
    id SERIAL PRIMARY KEY,
    location_name VARCHAR NOT NULL,
    group_name VARCHAR,
    address TEXT NOT NULL,
    meeting_day VARCHAR NOT NULL,
    meeting_time VARCHAR NOT NULL,
    codes VARCHAR,
    last_verified TIMESTAMP,
    deleted boolean DEFAULT FALSE
);





