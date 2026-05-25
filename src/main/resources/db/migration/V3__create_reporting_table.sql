CREATE TABLE T_reporting (
                             id UUID PRIMARY KEY,
                             date_creation TIMESTAMP NOT NULL,
                             type_operation VARCHAR(50) NOT NULL,
                             statut VARCHAR(50) NOT NULL,
                             niveau_importance VARCHAR(20) NOT NULL,
                             description TEXT NOT NULL
);

CREATE INDEX idx_reporting_type_status ON T_reporting(type_operation, statut);