package br.com.alura.forumHub.service;

import br.com.alura.forumHub.dto.CadastroResposta;
import br.com.alura.forumHub.model.Resposta;
import br.com.alura.forumHub.model.Topico;
import br.com.alura.forumHub.model.Usuario;
import br.com.alura.forumHub.repository.RespostaRepository;
import br.com.alura.forumHub.repository.TopicoRepository;
import br.com.alura.forumHub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RespostaService {

    @Autowired
    private RespostaRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    public Resposta cadastrar(CadastroResposta dados) {
        Usuario autor = usuarioRepository.findById(dados.autorId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Topico topico = topicoRepository.findById(dados.topicoId())
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado"));

        Resposta resposta = new Resposta(dados.mensagem(), autor, topico);
        return repository.save(resposta);
    }
}