-- Ensure database exists
CREATE DATABASE IF NOT EXISTS proctor_db;
USE proctor_db;

-- Clear existing data to avoid conflicts
DELETE FROM users;

-- Standard student user (password: password123)
-- The password hash below is for 'password123'
INSERT INTO users (username, password, full_name, role) 
VALUES ('student1', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOn2', 'Test Student', 'STUDENT');

-- Examiner user (password: password123)
INSERT INTO users (username, password, full_name, role) 
VALUES ('examiner1', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOn2', 'Test Examiner', 'EXAMINER');

-- Sample Exam (Access Code: EXAM101)
DELETE FROM exams;
INSERT INTO exams (title, access_code, start_time, end_time)
VALUES ('Final Computer Science Exam', 'EXAM101', NOW(), DATE_ADD(NOW(), INTERVAL 2 HOUR));
