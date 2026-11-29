-- ============================================================================
-- Base de Datos: techservices_db
-- Proyecto Formativo: Construcción de software integrador de tecnologías orientadas a servicios
-- Evidencia: GA7-220501096-AA2-EV02 (Módulo Web con Servlets, GET/POST y JSP)
-- Autor: Juan Felipe Castañeda Cortes
-- ============================================================================

CREATE DATABASE IF NOT EXISTS techservices_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE techservices_db;

CREATE TABLE IF NOT EXISTS orden_servicio (
    id_orden INT AUTO_INCREMENT PRIMARY KEY,
    codigo_orden VARCHAR(20) NOT NULL UNIQUE,
    cliente_nombre VARCHAR(100) NOT NULL,
    servicio_solicitado VARCHAR(120) NOT NULL,
    tecnico_asignado VARCHAR(100) NOT NULL,
    estado VARCHAR(30) NOT NULL DEFAULT 'PENDIENTE',
    valor_estimado DECIMAL(10, 2) NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

INSERT INTO orden_servicio (codigo_orden, cliente_nombre, servicio_solicitado, tecnico_asignado, estado, valor_estimado)
VALUES
('ORD-2026-001', 'Soluciones Globales SAS', 'Mantenimiento Servidores Linux', 'Juan Felipe Castañeda', 'EN PROCESO', 450000.00),
('ORD-2026-002', 'Innovaciones Tech Ltda', 'Configuración Red y Firewall', 'Carlos Zambrano', 'PENDIENTE', 320000.00),
('ORD-2026-003', 'Colegio San Juan', 'Auditoría Seguridad Informática', 'Juan Felipe Castañeda', 'FINALIZADO', 680000.00);
