-- ============================================
-- FLYWAY MIGRATION: V2__seed_data.sql
-- Carga inicial de perfis, usuários (BCrypt) e dados de teste
-- Senha padrão de todos os usuários de teste: 123456
-- ============================================

INSERT INTO role (id, name) VALUES
    (1, 'ROLE_USER'),
    (2, 'ROLE_OPERADOR'),
    (3, 'ROLE_ADMINISTRATOR');

-- Hash BCrypt ($2a$10$) gerado via Spring Security BCrypt para a senha: 123456
INSERT INTO `user` (id, name, password, email, image_url) VALUES
    ('11111111-1111-1111-1111-111111111111', 'Administrador', '$2a$10$9.jgxSFO2O7u12xuq8TEyOzVBN.YaaNmtSkwHaKs1vlX6umoycBsy', 'admin@frifas.com', NULL),
    ('22222222-2222-2222-2222-222222222222', 'Operador',      '$2a$10$9.jgxSFO2O7u12xuq8TEyOzVBN.YaaNmtSkwHaKs1vlX6umoycBsy', 'operador@frifas.com', NULL),
    ('33333333-3333-3333-3333-333333333333', 'Cliente Teste', '$2a$10$9.jgxSFO2O7u12xuq8TEyOzVBN.YaaNmtSkwHaKs1vlX6umoycBsy', 'user@frifas.com', NULL);

INSERT INTO user_roles (user_id, role_id) VALUES
    ('11111111-1111-1111-1111-111111111111', 3),
    ('22222222-2222-2222-2222-222222222222', 2),
    ('33333333-3333-3333-3333-333333333333', 1);

INSERT INTO raffle (id, title, description, point_value, point_quantity, prize_quantity, image_url, payment_link, contact_phone, end_date, status, owner_id, created_at) VALUES
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa1', 'Rifa iPhone 16 Pro', 'Rifa beneficente de um iPhone 16 Pro 256GB lacrado.', 10.00, 500, 1, NULL, 'https://pagamentos.frifas.com/iphone16', '89999990001', '2026-12-31 23:59:59', 'APPROVED', '11111111-1111-1111-1111-111111111111', NOW()),
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa2', 'Rifa PlayStation 5 Slim', 'PlayStation 5 Slim com 2 controles DualSense.', 5.00, 1000, 1, NULL, 'https://pagamentos.frifas.com/ps5', '89999990002', '2026-12-20 23:59:59', 'APPROVED', '22222222-2222-2222-2222-222222222222', NOW()),
    ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa3', 'Rifa Pix de R$ 2.000', 'Sorteio de 2 prêmios de R$ 1.000 via Pix.', 2.50, 1500, 2, NULL, 'https://pagamentos.frifas.com/pix2000', '89999990003', '2026-12-15 23:59:59', 'PENDING', '33333333-3333-3333-3333-333333333333', NOW());

INSERT INTO tickets (id, number, buyer_name, buyer_phone, status, raffle_id) VALUES
    ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb1', 1, 'João Silva', '89988881111', 'CONFIRMED', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa1'),
    ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb2', 2, 'Maria Souza', '89988882222', 'PENDING', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa1'),
    ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbb3', 3, NULL, NULL, 'AVAILABLE', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaa1');
