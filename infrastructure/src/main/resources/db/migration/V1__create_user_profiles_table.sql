-- V1__create_user_profiles_table.sql
CREATE TABLE IF NOT EXISTS user_profiles (
    user_id UUID NOT NULL PRIMARY KEY,
    username VARCHAR(30) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    street VARCHAR(255),
    city VARCHAR(255),
    country VARCHAR(255),
    date_of_birth DATE,
    status VARCHAR(50),
    failed_login_attempts INTEGER DEFAULT 0,
    created_at TIMESTAMP WITH TIME ZONE,
    updated_at TIMESTAMP WITH TIME ZONE
);

CREATE UNIQUE INDEX IF NOT EXISTS ux_user_profiles_email ON user_profiles (email);
