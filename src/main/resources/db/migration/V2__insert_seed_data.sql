INSERT INTO cursos (nombre, categoria) VALUES
('Spring Boot', 'Backend'),
('Java Persistencia', 'Backend'),
('Seguridad con JWT', 'Backend');

INSERT INTO usuarios (nombre, email, password, perfil, activo) VALUES
('Administrador', 'admin@forohub.com', '$2a$10$zYul6yAOByU58Mm3RxNlBee6MGDwBl.1RlvuW6EgqswgB1uPjKdwy', 'ROLE_ADMIN', TRUE),
('Mariana Lopez', 'mariana@forohub.com', '$2a$10$zYul6yAOByU58Mm3RxNlBee6MGDwBl.1RlvuW6EgqswgB1uPjKdwy', 'ROLE_USER', TRUE);

INSERT INTO topicos (titulo, mensaje, fecha_creacion, status, autor_id, curso_id) VALUES
('Error al levantar Spring Boot', 'La aplicación no inicia después de agregar Spring Security.', NOW(), 'ABIERTO', 2, 1),
('Duda con relaciones JPA', '¿Cuándo conviene usar FetchType.LAZY en @ManyToOne?', NOW(), 'RESPONDIDO', 1, 2);

INSERT INTO respuestas (mensaje, fecha_creacion, solucion, topico_id, autor_id) VALUES
('Revisa que tu endpoint de login esté permitido en la configuración de seguridad.', NOW(), TRUE, 1, 1),
('Sí, en la mayoría de casos conviene mantener LAZY para evitar consultas innecesarias.', NOW(), TRUE, 2, 2);
