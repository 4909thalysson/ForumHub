package br.com.alura.forumHub.service;

import br.com.alura.forumHub.dto.CadastroCurso;
import br.com.alura.forumHub.model.Curso;
import br.com.alura.forumHub.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CursoService {

    @Autowired
    private CursoRepository repository;

    public Curso cadastrar(CadastroCurso dados) {
        Curso curso = new Curso(dados.nome(), dados.categoria());
        return repository.save(curso);
    }
}