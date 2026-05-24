-- ============================================================
-- V2__seed_data.sql
-- Données initiales : 5 services + 8 plages horaires
-- ============================================================

-- Insertion des 5 services
INSERT INTO "T_Service" (id, ref, nom) VALUES
    (gen_random_uuid(), 'SRV-001', 'Archives'),
    (gen_random_uuid(), 'SRV-002', 'DAF'),
    (gen_random_uuid(), 'SRV-003', 'RH'),
    (gen_random_uuid(), 'SRV-004', 'Comptabilité'),
    (gen_random_uuid(), 'SRV-005', 'Affaires sociales')
ON CONFLICT (ref) DO NOTHING;

-- Insertion des 8 plages horaires (08h00 – 16h00, 1 heure chacune)
INSERT INTO "T_PlageHoraire" (id, heure_debut, heure_fin) VALUES
    (gen_random_uuid(), '08:00:00', '09:00:00'),
    (gen_random_uuid(), '09:00:00', '10:00:00'),
    (gen_random_uuid(), '10:00:00', '11:00:00'),
    (gen_random_uuid(), '11:00:00', '12:00:00'),
    (gen_random_uuid(), '12:00:00', '13:00:00'),
    (gen_random_uuid(), '13:00:00', '14:00:00'),
    (gen_random_uuid(), '14:00:00', '15:00:00'),
    (gen_random_uuid(), '15:00:00', '16:00:00')
ON CONFLICT (heure_debut, heure_fin) DO NOTHING;
