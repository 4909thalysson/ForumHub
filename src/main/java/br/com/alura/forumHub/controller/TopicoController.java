package br.com.alura.forumHub.controller;

import br.com.alura.forumHub.dto.CadastroTopico;
import br.com.alura.forumHub.dto.TopicoResponse;
import br.com.alura.forumHub.model.Topico;
import br.com.alura.forumHub.service.TopicoService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService service;

    @PostMapping
    public ResponseEntity<TopicoResponse> cadastrar(@Valid @RequestBody CadastroTopico dados){
        Topico topico = service.cadastrar(dados);
        TopicoResponse response = new TopicoResponse(topico.getId(), topico.getTitulo(), topico.getMensagem(), topico.getCurso().getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TopicoResponse>> listarTodos(){
        List<Topico> topicos = service.listarTodos();
        List<TopicoResponse> response = topicos.stream()
                .map(t -> new TopicoResponse(t.getId(), t.getTitulo(), t.getMensagem(), t.getCurso().getId()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/ping")
    public String ping(){
        return "API funcionando";
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponse> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody CadastroTopico dados) {

        Topico topicoAtualizado = service.atualizar(id, dados);
        TopicoResponse response = new TopicoResponse(
                topicoAtualizado.getId(),
                topicoAtualizado.getTitulo(),
                topicoAtualizado.getMensagem(),
                topicoAtualizado.getCurso().getId()
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        service.excluirLogico(id);
        return ResponseEntity.noContent().build();
    }
}