-- Tablas del gimnasio
CREATE TABLE socios (
                        id_socio        INT PRIMARY KEY,
                        nombre          VARCHAR(80) NOT NULL,
                        vence_membresia DATE NOT NULL          -- último día en que puede entrenar
);

CREATE TABLE clases (
                        id_clase INT PRIMARY KEY,
                        nombre   VARCHAR(60) NOT NULL,
                        fecha    DATE NOT NULL,
                        cupo     INT NOT NULL
);

CREATE TABLE reservas (
                          id_reserva INT AUTO_INCREMENT PRIMARY KEY,
                          id_socio   INT NOT NULL,
                          id_clase   INT NOT NULL,
                          estado     VARCHAR(10) NOT NULL,       -- RESERVADA, ASISTIO o CANCELADA
                          FOREIGN KEY (id_socio) REFERENCES socios (id_socio),
                          FOREIGN KEY (id_clase) REFERENCES clases (id_clase)
);