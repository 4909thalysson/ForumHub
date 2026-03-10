ALTER TABLE topicos
DROP CONSTRAINT IF EXISTS fk_topico_curso;

ALTER TABLE topicos
ADD CONSTRAINT fk_topico_curso
FOREIGN KEY (curso_id)
REFERENCES curso(id);