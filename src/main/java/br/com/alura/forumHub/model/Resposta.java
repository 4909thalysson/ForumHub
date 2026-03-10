package br.com.alura.forumHub.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Resposta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String mensagem;

    private LocalDateTime dataCriacao = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    @ManyToOne
    @JoinColumn(name = "topico_id")
    private Topico topico;

    // Construtores
    public Resposta() {}
    public Resposta(String mensagem, Usuario autor, Topico topico) {
        this.mensagem = mensagem;
        this.autor = autor;
        this.topico = topico;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public Usuario getAutor() { return autor; }
    public void setAutor(Usuario autor) { this.autor = autor; }
    public Topico getTopico() { return topico; }
    public void setTopico(Topico topico) { this.topico = topico; }
}