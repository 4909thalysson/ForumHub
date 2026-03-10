package br.com.alura.forumHub.controller;

import br.com.alura.forumHub.dto.CadastroUsuario;
import br.com.alura.forumHub.model.Usuario;
import br.com.alura.forumHub.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;


    @PostMapping
    public Usuario cadastrar(@RequestBody CadastroUsuario dados) {
        return usuarioService.cadastrar(dados);
    }


    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() {
        List<Usuario> usuarios = usuarioService.listarTodos();
        return ResponseEntity.ok(usuarios);
    }
}