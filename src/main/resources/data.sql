INSERT INTO risk_alerts (title, description, risk_type, severity, latitude, longitude, source, status, detected_at, created_at, updated_at)
VALUES
('Queimada detectada no Cerrado', 'Foco de calor identificado por satelite com aumento rapido de temperatura.', 'FIRE', 'HIGH', -15.7801, -47.9292, 'Orbital Sensor A1', 'OPEN', '2026-06-01T10:30:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Risco de enchente urbana', 'Volume de chuva acima do esperado em area de baixa drenagem.', 'FLOOD', 'MEDIUM', -23.5505, -46.6333, 'IoT River Gauge SP-02', 'IN_ANALYSIS', '2026-06-02T08:15:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Falha em infraestrutura critica', 'Sensor autonomo reportou oscilacao em torre de comunicacao.', 'INFRASTRUCTURE_FAILURE', 'CRITICAL', -22.9068, -43.1729, 'Autonomous Inspection Drone D7', 'OPEN', '2026-06-03T19:45:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
