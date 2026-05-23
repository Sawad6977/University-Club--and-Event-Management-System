
CREATE DATABASE IF NOT EXISTS university_events;
USE university_events;


CREATE TABLE IF NOT EXISTS students (
    user_id         INT PRIMARY KEY AUTO_INCREMENT,
    name            VARCHAR(100) NOT NULL,
    email           VARCHAR(100) UNIQUE NOT NULL,
    password        VARCHAR(255) NOT NULL,
    phone           VARCHAR(15),
    student_id      VARCHAR(20) UNIQUE NOT NULL,
    department      VARCHAR(100),
    year            INT DEFAULT 1,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS admins (
    user_id         INT PRIMARY KEY AUTO_INCREMENT,
    name            VARCHAR(100) NOT NULL,
    email           VARCHAR(100) UNIQUE NOT NULL,
    password        VARCHAR(255) NOT NULL,
    phone           VARCHAR(15),
    admin_code      VARCHAR(20) UNIQUE NOT NULL,
    designation     VARCHAR(100),
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE IF NOT EXISTS clubs (
    club_id         INT PRIMARY KEY AUTO_INCREMENT,
    club_name       VARCHAR(100) UNIQUE NOT NULL,
    description     TEXT,
    category        ENUM('TECHNICAL', 'CULTURAL', 'SPORTS') NOT NULL,
    president_id    INT,
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (president_id) REFERENCES students(user_id) ON DELETE SET NULL
);


CREATE TABLE IF NOT EXISTS club_members (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    club_id         INT NOT NULL,
    student_id      INT NOT NULL,
    joined_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY unique_membership (club_id, student_id),
    FOREIGN KEY (club_id) REFERENCES clubs(club_id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES students(user_id) ON DELETE CASCADE
);


CREATE TABLE IF NOT EXISTS events (
    event_id            INT PRIMARY KEY AUTO_INCREMENT,
    title               VARCHAR(200) NOT NULL,
    description         TEXT,
    date                VARCHAR(20),
    venue               VARCHAR(200),
    max_participants    INT DEFAULT 50,
    budget              DECIMAL(10,2) DEFAULT 0.00,
    status              ENUM('PENDING', 'APPROVED', 'CANCELLED') DEFAULT 'PENDING',
    club_id             INT,
    event_type          ENUM('TECHNICAL', 'CULTURAL', 'SPORTS') NOT NULL,
    created_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (club_id) REFERENCES clubs(club_id) ON DELETE SET NULL
);


CREATE TABLE IF NOT EXISTS registrations (
    registration_id     INT PRIMARY KEY AUTO_INCREMENT,
    student_id          INT NOT NULL,
    event_id            INT NOT NULL,
    registration_date   VARCHAR(20),
    status              ENUM('PENDING', 'APPROVED', 'REJECTED') DEFAULT 'PENDING',
    attended            BOOLEAN DEFAULT FALSE,
    remarks             TEXT,
    created_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY unique_registration (student_id, event_id),
    FOREIGN KEY (student_id) REFERENCES students(user_id) ON DELETE CASCADE,
    FOREIGN KEY (event_id) REFERENCES events(event_id) ON DELETE CASCADE
);


INSERT IGNORE INTO admins (name, email, password, phone, admin_code, designation)
VALUES ('System Administrator', 'admin@university.edu', 'admin123', '9876543210', 'ADM001', 'Event Coordinator');


INSERT IGNORE INTO clubs (club_name, description, category, president_id)
VALUES
('Programming Club', 'Coding, hackathons and competitive programming', 'TECHNICAL', NULL),
('Robotics Club', 'Robotics design and automation', 'TECHNICAL', NULL),
('Cultural Club', 'Dance, music, drama and fine arts', 'CULTURAL', NULL),
('Sports Club', 'Football, cricket and athletics', 'SPORTS', NULL);


INSERT IGNORE INTO students (name, email, password, phone, student_id, department, year)
VALUES ('Ravi Kumar', 'ravi@university.edu', 'pass123', '9876543211', 'CS2024001', 'Computer Science', 2);


INSERT IGNORE INTO events (title, description, date, venue, max_participants, budget, status, club_id, event_type)
VALUES ('Java Hackathon 2025', 'Annual Java coding competition for all students', '2025-08-15', 'CS Lab Block A', 60, 25000.00, 'APPROVED', 1, 'TECHNICAL');

INSERT IGNORE INTO events (title, description, date, venue, max_participants, budget, status, club_id, event_type)
VALUES ('Annual Cultural Fest', 'Song, dance and drama performances', '2025-09-10', 'University Auditorium', 200, 50000.00, 'APPROVED', 3, 'CULTURAL');

INSERT IGNORE INTO events (title, description, date, venue, max_participants, budget, status, club_id, event_type)
VALUES ('Inter-Department Cricket', 'Cricket tournament between departments', '2025-08-20', 'University Ground', 100, 15000.00, 'PENDING', 4, 'SPORTS');
