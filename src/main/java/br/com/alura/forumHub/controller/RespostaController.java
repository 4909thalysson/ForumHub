package br.com.alura.forumHub.controller;

import br.com.alura.forumHub.dto.RespostaDTO;
import br.com.alura.forumHub.dto.RespostaRequest;
import br.com.alura.forumHub.model.Resposta;
import br.com.alura.forumHub.model.Topico;
import br.com.alura.forumHub.model.Usuario;
import br.com.alura.forumHub.repository.RespostaRepository;
import br.com.alura.forumHub.repository.TopicoRepository;
import br.com.alura.forumHub.repository.UsuarioRepository;
import br.com.alura.forumHub.dto.RespostaDTO;
import br.com.alura.forumHub.dto.RespostaRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/respostas")
public class RespostaController {

    @Autowired
    private RespostaRepository respostaRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Criar resposta
    @PostMapping
    public ResponseEntity<?> criarResposta(@RequestBody RespostaRequest request) {
        Optional<Topico> topico = topicoRepository.findById(request.topicoId());
        Optional<Usuario> autor = usuarioRepository.findById(request.autorId());

        if (topico.isEmpty() || autor.isEmpty()) {
            return ResponseEntity.badRequest().body("Tópico ou autor não encontrados");
        }

        Resposta resposta = new Resposta(request.mensagem(), autor.get(), topico.get());
        respostaRepository.save(resposta);

        // Retorna DTO
        RespostaDTO dto = new RespostaDTO(
                resposta.getId(),
                resposta.getMensagem(),
                resposta.getAutor().getNome(),
                resposta.getTopico().getId(),
                resposta.getDataCriacao()
        );

        return ResponseEntity.ok(dto);
    }

    // Listar todas as respostas
    @GetMapping
    public List<RespostaDTO> listarRespostas() {
        return respostaRepository.findAll().stream()
                .map(r -> new RespostaDTO(
                        r.getId(),
                        r.getMensagem(),
                        r.getAutor().getNome(),
                        r.getTopico().getId(),
                        r.getDataCriacao()
                ))
                .collect(Collectors.toList());
    }

    // Listar respostas de um tópico específico
    @GetMapping("/topico/{topicoId}")
    public ResponseEntity<?> listarRespostasPorTopico(@PathVariable Long topicoId) {
        Optional<Topico> topico = topicoRepository.findById(topicoId);
        if (topico.isEmpty()) {
            return ResponseEntity.badRequest().body("Tópico não encontrado");
        }

        List<RespostaDTO> respostasDTO = respostaRepository.findByTopicoId(topicoId)
                .stream()
                .map(r -> new RespostaDTO(
                        r.getId(),
                        r.getMensagem(),
                        r.getAutor().getNome(),
                        r.getTopico().getId(),
                        r.getDataCriacao()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(respostasDTO);
    }
}