-- Datos ficticios para las pruebas
INSERT INTO socios VALUES
                       (1, 'Laura Gómez',    '2026-12-15'),   -- vence el mismo día de la clase de Yoga
                       (2, 'Andrés Peña',    '2027-03-31'),
                       (3, 'Sofía Rincón',   '2026-11-30'),   -- membresía vencida
                       (4, 'Mateo Díaz',     '2027-06-30'),
                       (5, 'Valentina Ruiz', '2027-01-31'),
                       (6, 'Daniela Ortiz',  '2027-02-28');

INSERT INTO clases VALUES
                       (1, 'Spinning', '2026-12-10', 10),
                       (2, 'Yoga',     '2026-12-15', 3),
                       (3, 'Boxeo',    '2026-12-12', 1);      -- un solo cupo, ya ocupado

INSERT INTO reservas (id_socio, id_clase, estado) VALUES
                                                      (1, 1, 'ASISTIO'),
                                                      (2, 1, 'ASISTIO'),
                                                      (5, 1, 'ASISTIO'),
                                                      (6, 1, 'RESERVADA'),                   -- reservó, pero no asistió
                                                      (4, 1, 'CANCELADA'),
                                                      (2, 3, 'RESERVADA');