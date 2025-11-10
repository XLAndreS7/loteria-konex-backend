
INSERT INTO cliente (nombre, correo) 
VALUES ('Andres Falla', 'andres@konex.com');

INSERT INTO cliente (nombre, correo) 
VALUES ('Juan Potes', 'juan@konex.com');

INSERT INTO sorteo (nombre, fecha) 
VALUES ('Sorteo de Navidad', '2025-12-25');

INSERT INTO sorteo (nombre, fecha) 
VALUES ('Sorteo Año Nuevo', '2026-01-01');

INSERT INTO billete (numero, precio, estado, sorteo_id, cliente_id) 
VALUES ('001', 10000, 'VENDIDO', 1, 1);

INSERT INTO billete (numero, precio, estado, sorteo_id, cliente_id) 
VALUES ('002', 10000, 'DISPONIBLE', 1, NULL);

-- Para el Sorteo de Año Nuevo (id autogenerado = 2)
INSERT INTO billete (numero, precio, estado, sorteo_id, cliente_id) 
VALUES ('003', 15000, 'DISPONIBLE', 2, NULL);

INSERT INTO billete (numero, precio, estado, sorteo_id, cliente_id) 
VALUES ('004', 15000, 'VENDIDO', 2, 2);

