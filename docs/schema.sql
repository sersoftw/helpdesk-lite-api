-- Esquema aproximado generado por JPA/Hibernate
-- No es necesario ejecutarlo manualmente si usas H2 con spring.jpa.hibernate.ddl-auto=create-drop.

CREATE TABLE tickets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(120) NOT NULL,
    descripcion VARCHAR(800) NOT NULL,
    estado VARCHAR(20) NOT NULL,
    prioridad VARCHAR(20) NOT NULL,
    responsable VARCHAR(80),
    fecha_creacion TIMESTAMP NOT NULL,
    fecha_cierre TIMESTAMP
);
