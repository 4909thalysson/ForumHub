package br.com.alura.forumHub.repository;

import br.com.alura.forumHub.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {}