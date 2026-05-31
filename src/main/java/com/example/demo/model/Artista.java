package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.Cores;
import jakarta.persistence.*;

@Entity
@Table(name = "artistas")

public class Artista{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nome;
    @Enumerated(EnumType.STRING)
    private Tipo tipos;

    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Musica> musicas = new ArrayList<>();


    public Artista(){}

    public Artista (String nome, Tipo tipos){
        this.nome = nome;
        this.tipos = tipos;
    }

    public List<Musica> getMusicas() {
        return musicas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarMusica(Musica musica){
        musica.setArtista(this);
        this.musicas.add(musica);

    }

    public void setMusicas(List<Musica> musicas) {
        musicas.forEach(m -> m.setArtista(this));
        this.musicas = musicas;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return Cores.VERMELHO_BRIGHT + "Artista | " +
                "nome: " + Cores.RESET + nome + " | " + Cores.VERMELHO_BRIGHT +
                "tipo: " + Cores.RESET + tipos;
    }
}
