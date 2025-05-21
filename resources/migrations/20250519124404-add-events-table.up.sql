
CREATE TABLE IF NOT EXISTS events (
    id SERIAL PRIMARY KEY,
    event_title varchar(255) NOT NULL,
    secondary_title varchar(255),
    contact_name varchar(255),
    event_date timestamp NOT NULL,
    event_time_formatted varchar(255),
    address varchar(255) NOT NULL,
    comments varchar(255),
    deleted boolean DEFAULT FALSE

);