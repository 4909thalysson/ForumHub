package br.com.alura.forumHub.controller;

import br.com.alura.forumHub.model.Curso;
import br.com.alura.forumHub.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/curso")
public class CursoController {

    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    public ResponseEntity<Curso> criarCurso(@RequestBody Curso curso) {
        Curso salvo = cursoRepository.save(curso);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping
    public ResponseEntity<List<Curso>> listarCurso() {
        return ResponseEntity.ok(cursoRepository.findAll());
    }
}