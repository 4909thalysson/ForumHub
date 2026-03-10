package br.com.alura.forumHub.service;

import br.com.alura.forumHub.dto.CadastroTopico;
import br.com.alura.forumHub.model.Topico;
import br.com.alura.forumHub.model.Usuario;
import br.com.alura.forumHub.model.Curso;
import br.com.alura.forumHub.repository.TopicoRepository;
import br.com.alura.forumHub.repository.UsuarioRepository;
import br.com.alura.forumHub.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.List;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public Topico cadastrar(CadastroTopico dados){
        Usuario autor = usuarioRepository.findById(dados.autorId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Curso curso = cursoRepository.findById(dados.cursoId())
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        Topico topico = new Topico(dados, curso);
        topico.setAutor(autor);

        return topicoRepository.save(topico);
    }

    public List<Topico> listarTodos() {
        return topicoRepository.findAllByStatus("ATIVO");
    }

    public Topico atualizar(Long id, CadastroTopico dados){
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado"));

        topico.setTitulo(dados.titulo());
        topico.setMensagem(dados.mensagem());

        if (dados.cursoId() != null) {
            Curso curso = cursoRepository.findById(dados.cursoId())
                    .orElseThrow(() -> new RuntimeException("Curso não encontrado"));
            topico.setCurso(curso);
        }

        return topicoRepository.save(topico);
    }

    @Transactional
    public void excluirLogico(Long id){
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado"));
        topico.setStatus("INATIVO");
        // Não precisa chamar save() dentro de @Transactional, JPA vai detectar a mudança
    }
}