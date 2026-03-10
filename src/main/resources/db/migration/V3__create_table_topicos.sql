CREATE TABLE topicos (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    mensagem TEXT NOT NULL,
    data_criacao TIMESTAMP NOT NULL,
    status VARCHAR(50),

    autor_id BIGINT NOT NULL,
    curso_id BIGINT NOT NULL,

    CONSTRAINT fk_topico_autor
        FOREIGN KEY (autor_id)
        REFERENCES usuarios(id),

    CONSTRAINT fk_topico_curso
        FOREIGN KEY (curso_id)
        REFERENCES cursos(id)
);