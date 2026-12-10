-- Run this on the learning_platform database (USE learning_platform;)

CREATE TABLE courses (
    id          INT       NOT NULL AUTO_INCREMENT,
    title       VARCHAR(150) NOT NULL,
    description VARCHAR(1000),
    status      VARCHAR(20)  NOT NULL,
    created_at  DATETIME(6)  NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE cohorts (
    id         INT       NOT NULL AUTO_INCREMENT,
    name       VARCHAR(100) NOT NULL,
    start_date DATE         NOT NULL,
    end_date   DATE         NOT NULL,
    status     VARCHAR(20)  NOT NULL,
    created_at DATETIME(6)  NOT NULL,
    course_id  INT       NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_cohorts_course FOREIGN KEY (course_id) REFERENCES courses (id)
);

CREATE TABLE enrolments (
    id            INT       NOT NULL AUTO_INCREMENT,
    learner_name  VARCHAR(100) NOT NULL,
    learner_email VARCHAR(100) NOT NULL,
    enrolled_at   DATETIME(6)  NOT NULL,
    cohort_id     INT       NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_enrolments_cohort FOREIGN KEY (cohort_id) REFERENCES cohorts (id),
    CONSTRAINT uk_enrolments_email_cohort UNIQUE (learner_email, cohort_id)
);