-- #################################
-- Script de Creación de Tablas
-- Base de Datos: CrudPark
-- #################################

-- 1. Tabla de Operadores (para login y registro de operaciones)
CREATE TABLE operadores (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    usuario VARCHAR(50) UNIQUE NOT NULL,
    password_hash TEXT NOT NULL, -- Se recomienda almacenar un hash de la contraseña, no la contraseña plana
    email VARCHAR(100) NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    fecha_creacion TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP WITHOUT TIME ZONE
);

-- 2. Tabla de Tarifas (para definir reglas de cobro)
CREATE TABLE tarifas (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    valor_base_hora DECIMAL(10, 2) NOT NULL,
    valor_adicional_fraccion DECIMAL(10, 2) NOT NULL,
    tope_diario DECIMAL(10, 2) NULL, -- Opcional
    tiempo_gracia_minutos INTEGER NOT NULL DEFAULT 30, -- Requerimiento: 30 minutos mínimo
    activa BOOLEAN NOT NULL DEFAULT TRUE,
    fecha_creacion TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

select * from tickets;
-- 3. Tabla de Personas/Clientes con Mensualidad
CREATE TABLE clientes_mensualidad (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NULL,
    placa VARCHAR(10) UNIQUE NOT NULL, -- La placa identifica al vehículo con mensualidad
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    fecha_creacion TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP WITHOUT TIME ZONE
);

-- 4. Tabla de Mensualidades (rangos de vigencia para una placa/cliente)
CREATE TABLE mensualidades (
    id SERIAL PRIMARY KEY,
    cliente_id INTEGER NOT NULL REFERENCES clientes_mensualidad(id),
    placa VARCHAR(10) NOT NULL, -- Duplicamos placa por conveniencia y optimización en consultas de ingreso
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL,
    activa BOOLEAN NOT NULL DEFAULT TRUE,
    fecha_creacion TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    -- Restricción para asegurar que no haya rangos de fechas superpuestos activos para la misma placa
    CONSTRAINT uq_mensualidad_activa UNIQUE (placa, fecha_inicio, fecha_fin) -- Puede requerir lógica más compleja en la aplicación para evitar solapamiento total
);

-- 5. Tabla de Tickets (registro de ingresos y salidas de vehículos)
CREATE TABLE tickets (
    id SERIAL PRIMARY KEY, -- Folio o número de ticket
    placa VARCHAR(10) NOT NULL,
    tipo_vehiculo VARCHAR(20) NOT NULL, -- Ej: 'Invitado', 'Mensualidad'
    fecha_hora_ingreso TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    fecha_hora_salida TIMESTAMP WITHOUT TIME ZONE NULL,
    operador_ingreso_id INTEGER REFERENCES operadores(id),
    operador_salida_id INTEGER REFERENCES operadores(id) NULL,
    codigo_qr TEXT NOT NULL, -- Ej: TICKET:000123|PLATE:ABC123|DATE:1734204300
    estado VARCHAR(30) NOT NULL DEFAULT 'Abierto'
);

-- Ahora sí, el índice único condicional
CREATE UNIQUE INDEX idx_ticket_unico_abierto
ON tickets (placa)
WHERE estado = 'Abierto';


-- 6. Tabla de Pagos (solo para tickets de 'Invitado' que superan el tiempo de gracia)
CREATE TABLE pagos (
    id SERIAL PRIMARY KEY,
    ticket_id INTEGER UNIQUE NOT NULL REFERENCES tickets(id), -- Un pago por ticket
    monto_cobrado DECIMAL(10, 2) NOT NULL,
    metodo_pago VARCHAR(50) NOT NULL, -- Ej: 'Efectivo', 'Tarjeta'
    tiempo_estadia_minutos INTEGER NOT NULL,
    tarifa_aplicada_id INTEGER REFERENCES tarifas(id),
    fecha_hora_pago TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    operador_id INTEGER NOT NULL REFERENCES operadores(id)
);

-- 7. Tabla de Turnos de Operador (Requerimiento opcional)
CREATE TABLE turnos_operador (
    id SERIAL PRIMARY KEY,
    operador_id INTEGER NOT NULL REFERENCES operadores(id),
    fecha_hora_inicio TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    fecha_hora_fin TIMESTAMP WITHOUT TIME ZONE NULL,
    ingresos_registrados INTEGER NOT NULL DEFAULT 0,
    cobros_totales DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    estado VARCHAR(20) NOT NULL DEFAULT 'Abierto' -- 'Abierto', 'Cerrado'
);

-- Índice único condicional (asegura un solo turno abierto por operador)
CREATE UNIQUE INDEX idx_turno_unico_abierto
ON turnos_operador (operador_id)
WHERE estado = 'Abierto';


-- #################################
-- Script de Inserción de Datos Iniciales (Opcional, para pruebas)
-- #################################

-- Insertar un operador inicial (la contraseña se recomienda hacer hash)
-- Ejemplo: 'admin' (password_hash debe ser el hash real de la contraseña)
INSERT INTO operadores (nombre, usuario, password_hash, email, activo) VALUES
('Admin', 'admin', 'admin123','admin@gmail.com', TRUE);

-- Insertar una tarifa inicial
INSERT INTO tarifas (nombre, valor_base_hora, valor_adicional_fraccion, tope_diario, tiempo_gracia_minutos, activa) VALUES
('Tarifa Estándar', 5000.00, 2500.00, 30000.00, 30, TRUE);

-- Insertar un cliente de mensualidad para prueba
INSERT INTO clientes_mensualidad (nombre, email, placa, activo) VALUES
('Cliente Frecuente', 'frecuente@mail.com', 'ABC123', TRUE);

-- Insertar una mensualidad activa para el cliente de prueba
INSERT INTO mensualidades (cliente_id, placa, fecha_inicio, fecha_fin, activa) VALUES
(1, 'ABC123', '2025-10-01', '2025-11-01', TRUE);