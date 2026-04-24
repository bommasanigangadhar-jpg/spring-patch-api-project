
-- Create the main users table
CREATE TABLE user_registration (
    id SERIAL PRIMARY KEY,
    user_name VARCHAR(50) NOT NULL UNIQUE,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    primary_email VARCHAR(255) NOT NULL UNIQUE,
    github_profile VARCHAR(255),
    linkedin_profile VARCHAR(255),
    twitter_profile VARCHAR(255),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Create a table for secondary emails (One-to-Many)
CREATE TABLE user_secondary_emails (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL REFERENCES user_registration(id) ON DELETE CASCADE,
    email VARCHAR(255) NOT NULL,
    CONSTRAINT unique_user_email UNIQUE(user_id, email)
);

-- Indexing for performance
CREATE INDEX idx_users_user_name ON user_registration(user_name);
CREATE INDEX idx_secondary_emails_user_id ON user_secondary_emails(user_id);
