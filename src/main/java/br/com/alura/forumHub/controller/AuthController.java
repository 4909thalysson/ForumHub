package br.com.alura.forumHub.controller;

import br.com.alura.forumHub.dto.CadastroUsuario;
import br.com.alura.forumHub.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody CadastroUsuario dados) {

        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(dados.email(), dados.senha());

        Authentication auth = authManager.authenticate(authToken);

        return ResponseEntity.ok("Usuário autenticado com sucesso!");
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody CadastroUsuario dados) {
        usuarioService.cadastrar(dados);
        return ResponseEntity.ok("Usuário registrado com sucesso!");
    }
}