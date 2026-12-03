CREATE TABLE project_tasks (
    id BIGINT NOT NULL AUTO_INCREMENT,
    project_id BIGINT NOT NULL,
    title VARCHAR(160) NOT NULL,
    description VARCHAR(2000),
    status VARCHAR(20) NOT NULL,
    due_date DATE,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_project_tasks PRIMARY KEY (id),
    CONSTRAINT fk_project_tasks_project FOREIGN KEY (project_id) REFERENCES projects(id)
);
CREATE INDEX idx_tasks_project ON project_tasks(project_id);

CREATE TABLE payments (
    id BIGINT NOT NULL AUTO_INCREMENT,
    project_id BIGINT NOT NULL,
    amount DECIMAL(14,2) NOT NULL,
    paid_at DATE NOT NULL,
    note VARCHAR(500),
    CONSTRAINT pk_payments PRIMARY KEY (id),
    CONSTRAINT fk_payments_project FOREIGN KEY (project_id) REFERENCES projects(id),
    CONSTRAINT ck_payments_amount_positive CHECK (amount > 0)
);
CREATE INDEX idx_payments_project ON payments(project_id);

CREATE TABLE expenses (
    id BIGINT NOT NULL AUTO_INCREMENT,
    project_id BIGINT NOT NULL,
    amount DECIMAL(14,2) NOT NULL,
    category VARCHAR(120) NOT NULL,
    spent_at DATE NOT NULL,
    note VARCHAR(500),
    CONSTRAINT pk_expenses PRIMARY KEY (id),
    CONSTRAINT fk_expenses_project FOREIGN KEY (project_id) REFERENCES projects(id),
    CONSTRAINT ck_expenses_amount_positive CHECK (amount > 0)
);
CREATE INDEX idx_expenses_project ON expenses(project_id);

CREATE TABLE client_feedback (
    id BIGINT NOT NULL AUTO_INCREMENT,
    project_id BIGINT NOT NULL,
    rating INTEGER NOT NULL,
    comment VARCHAR(2000),
    created_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_client_feedback PRIMARY KEY (id),
    CONSTRAINT fk_client_feedback_project FOREIGN KEY (project_id) REFERENCES projects(id),
    CONSTRAINT ck_feedback_rating CHECK (rating BETWEEN 1 AND 5)
);
CREATE INDEX idx_feedback_project ON client_feedback(project_id);
