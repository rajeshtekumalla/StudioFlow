CREATE TABLE clients (
    id BIGINT NOT NULL AUTO_INCREMENT,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(254) NOT NULL,
    phone_number VARCHAR(30) NOT NULL,
    address VARCHAR(500),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_clients PRIMARY KEY (id),
    CONSTRAINT uk_clients_email UNIQUE (email)
);
CREATE INDEX idx_clients_full_name ON clients(full_name);

CREATE TABLE projects (
    id BIGINT NOT NULL AUTO_INCREMENT,
    project_name VARCHAR(160) NOT NULL,
    description VARCHAR(2000),
    client_id BIGINT NOT NULL,
    project_type VARCHAR(20) NOT NULL,
    project_status VARCHAR(20) NOT NULL,
    estimated_budget DECIMAL(14,2),
    start_date DATE,
    expected_end_date DATE,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_projects PRIMARY KEY (id),
    CONSTRAINT fk_projects_client FOREIGN KEY (client_id) REFERENCES clients(id)
);
CREATE INDEX idx_projects_client ON projects(client_id);
CREATE INDEX idx_projects_status ON projects(project_status);
CREATE INDEX idx_projects_type ON projects(project_type);
CREATE INDEX idx_projects_name ON projects(project_name);
CREATE INDEX idx_projects_created ON projects(created_at);
