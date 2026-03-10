package br.com.alura.forumHub.repository;

import br.com.alura.forumHub.model.Topico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    List<Topico> findByStatus(String status);

    List<Topico> findAllByStatus(String ativo);
}