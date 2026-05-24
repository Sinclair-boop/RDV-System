-- ============================================================
-- V1__create_schema.sql
-- Schéma relationnel normalisé pour RDVSystem
-- ============================================================

-- Table des utilisateurs (clients, responsables, admins)
CREATE TABLE IF NOT EXISTS "T_User" (
    id          UUID         PRIMARY KEY DEFAULT gen_random_uuid(),
    ref         VARCHAR(50)  UNIQUE NOT NULL,
    nom         VARCHAR(100) NOT NULL,
    prenom      VARCHAR(100) NOT NULL,
    email       VARCHAR(150) UNIQUE NOT NULL,
    telephone   VARCHAR(20),
    password    VARCHAR(255) NOT NULL,
    roles       VARCHAR(100) NOT NULL,
    created_at  TIMESTAMP    DEFAULT NOW()
);

-- Table des services (Archives, DAF, RH, Comptabilité, Affaires sociales)
CREATE TABLE IF NOT EXISTS "T_Service" (
    id   UUID        PRIMARY KEY DEFAULT gen_random_uuid(),
    ref  VARCHAR(50) UNIQUE NOT NULL,
    nom  VARCHAR(100) UNIQUE NOT NULL
);

-- Table des plages horaires (08h–16h, une heure chacune)
CREATE TABLE IF NOT EXISTS "T_PlageHoraire" (
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    heure_debut TIME NOT NULL,
    heure_fin   TIME NOT NULL,
    CONSTRAINT uq_plage_horaire UNIQUE (heure_debut, heure_fin)
);

-- Table des rendez-vous
CREATE TABLE IF NOT EXISTS "T_Rdv" (
    id              UUID         PRIMARY KEY DEFAULT gen_random_uuid(),
    ref_rdv         VARCHAR(50)  UNIQUE NOT NULL,
    motif_rdv       TEXT,
    date_rdv        DATE         NOT NULL,
    statut          VARCHAR(20)  NOT NULL DEFAULT 'PENDING',
    version         INTEGER      NOT NULL DEFAULT 0,
    service_id      UUID         NOT NULL REFERENCES "T_Service"(id),
    responsable_id  UUID         NOT NULL REFERENCES "T_User"(id),
    plage_id        UUID         NOT NULL REFERENCES "T_PlageHoraire"(id),
    created_at      TIMESTAMP    DEFAULT NOW(),

    -- Contrainte : un responsable ne peut avoir qu'un seul RDV actif par plage et par jour
    CONSTRAINT uq_responsable_plage_date UNIQUE (responsable_id, plage_id, date_rdv)
);

-- Table de jointure RDV <-> Clients (max 2 clients par RDV)
CREATE TABLE IF NOT EXISTS "T_Rdv_Clients" (
    rdv_id    UUID NOT NULL REFERENCES "T_Rdv"(id) ON DELETE CASCADE,
    client_id UUID NOT NULL REFERENCES "T_User"(id),
    PRIMARY KEY (rdv_id, client_id)
);

-- Index pour optimiser les recherches fréquentes
CREATE INDEX IF NOT EXISTS idx_rdv_responsable    ON "T_Rdv"(responsable_id);
CREATE INDEX IF NOT EXISTS idx_rdv_service         ON "T_Rdv"(service_id);
CREATE INDEX IF NOT EXISTS idx_rdv_date            ON "T_Rdv"(date_rdv);
CREATE INDEX IF NOT EXISTS idx_rdv_statut          ON "T_Rdv"(statut);
CREATE INDEX IF NOT EXISTS idx_rdv_clients_client  ON "T_Rdv_Clients"(client_id);
