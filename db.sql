CREATE TABLE faculty
(
    faculty_id        SERIAL PRIMARY KEY,
    name              VARCHAR(100) UNIQUE NOT NULL,
    description       TEXT,
    location          VARCHAR(100),
    dean              VARCHAR(100),
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    active            BOOLEAN   DEFAULT TRUE
);

CREATE TABLE career
(
    career_id         SERIAL PRIMARY KEY,
    faculty_id        INTEGER      NOT NULL,
    name              VARCHAR(100) NOT NULL,
    description       TEXT,
    semester_length   INTEGER      NOT NULL,
    degree_awarded    VARCHAR(100),
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    active            BOOLEAN   DEFAULT TRUE,
    CONSTRAINT fk_faculty FOREIGN KEY (faculty_id)
        REFERENCES faculty (faculty_id) ON DELETE RESTRICT,
    CONSTRAINT uk_career_name UNIQUE (name)
);

CREATE TABLE course
(
    course_id         SERIAL PRIMARY KEY,
    career_id         INTEGER            NOT NULL,
    code              VARCHAR(20) UNIQUE NOT NULL,
    name              VARCHAR(100)       NOT NULL,
    description       TEXT,
    credits           INTEGER            NOT NULL CHECK (credits > 0),
    semester_level    INTEGER            NOT NULL CHECK (semester_level > 0),
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    active            BOOLEAN   DEFAULT TRUE,
    CONSTRAINT fk_career FOREIGN KEY (career_id)
        REFERENCES career (career_id) ON DELETE RESTRICT
);

CREATE TABLE prerequisite
(
    prerequisite_id    SERIAL PRIMARY KEY,
    course_id          INTEGER NOT NULL,
    required_course_id INTEGER NOT NULL,
    registration_date  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_course FOREIGN KEY (course_id)
        REFERENCES course (course_id) ON DELETE CASCADE,
    CONSTRAINT fk_required_course FOREIGN KEY (required_course_id)
        REFERENCES course (course_id) ON DELETE CASCADE,
    CONSTRAINT uk_prerequisite UNIQUE (course_id, required_course_id),
    CONSTRAINT ck_different_courses CHECK (course_id != required_course_id)
);

CREATE TABLE teacher
(
    teacher_id        SERIAL PRIMARY KEY,
    name              VARCHAR(50)         NOT NULL,
    last_name         VARCHAR(50)         NOT NULL,
    document_number   VARCHAR(20) UNIQUE  NOT NULL,
    email             VARCHAR(100) UNIQUE NOT NULL,
    phone_number      VARCHAR(20),
    specialty         VARCHAR(100),
    academic_degree   VARCHAR(100),
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    active            BOOLEAN   DEFAULT TRUE
);

CREATE TABLE student
(
    student_id      SERIAL PRIMARY KEY,
    document_number VARCHAR(20) UNIQUE  NOT NULL,
    name            VARCHAR(50)         NOT NULL,
    last_name       VARCHAR(50)         NOT NULL,
    email           VARCHAR(100) UNIQUE NOT NULL,
    phone_number    VARCHAR(20),
    date_of_birth   DATE                NOT NULL,
    address         VARCHAR(200),
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    active          BOOLEAN   DEFAULT TRUE
);

CREATE TABLE section
(
    section_id   SERIAL PRIMARY KEY,
    course_id    INTEGER     NOT NULL,
    teacher_id   INTEGER     NOT NULL,
    code         VARCHAR(20) NOT NULL,
    max_capacity INTEGER     NOT NULL CHECK (max_capacity > 0),
    active       BOOLEAN   DEFAULT TRUE,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMP,
    CONSTRAINT fk_course FOREIGN KEY (course_id)
        REFERENCES course (course_id) ON DELETE RESTRICT,
    CONSTRAINT fk_teacher FOREIGN KEY (teacher_id)
        REFERENCES teacher (teacher_id) ON DELETE RESTRICT,
    CONSTRAINT uk_section_code UNIQUE (course_id, code)
);


CREATE TABLE enrollment
(
    enrollment_id          SERIAL PRIMARY KEY,
    student_id             INTEGER        NOT NULL,
    section_id             INTEGER        NOT NULL,
    enrolled_at            TIMESTAMP      DEFAULT CURRENT_TIMESTAMP,
    cancelled_at           TIMESTAMP,
    completed_at           TIMESTAMP,
    cost                   NUMERIC(10, 2) NOT NULL CHECK (cost >= 0),
    paid_total             NUMERIC(10, 2) DEFAULT 0 CHECK (paid_total >= 0),
    last_payment_reference VARCHAR(100),
    status                 VARCHAR(20)    NOT NULL CHECK (status IN ('PENDING', 'PAID', 'CANCELLED', 'COMPLETED')),
    updated_at             TIMESTAMP,
    CONSTRAINT fk_student FOREIGN KEY (student_id)
        REFERENCES student (student_id) ON DELETE RESTRICT,
    CONSTRAINT fk_section FOREIGN KEY (section_id)
        REFERENCES section (section_id) ON DELETE RESTRICT,
    CONSTRAINT uk_enrollment UNIQUE (student_id, section_id)
);


CREATE TABLE grade
(
    grade_id      SERIAL PRIMARY KEY,
    enrollment_id INTEGER NOT NULL UNIQUE,
    score         NUMERIC(5, 2) CHECK (score >= 0 AND score <= 20),
    observation   TEXT,
    score_set_at  TIMESTAMP,
    passed        BOOLEAN   DEFAULT FALSE,
    finalized     BOOLEAN   DEFAULT FALSE,
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP,
    CONSTRAINT fk_enrollment FOREIGN KEY (enrollment_id)
        REFERENCES enrollment (enrollment_id) ON DELETE RESTRICT
);
