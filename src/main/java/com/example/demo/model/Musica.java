package com.example.demo.model;

import com.example.demo.Cores;
import jakarta.persistence.*;

@Entity
@Table(name = "musicas")
public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String album;

    @ManyToOne
    @JoinColumn(name = "artista_id")
    private Artista artista;

    public Musica(){}

   public Musica(String titulo, String album){
       this.album = album;
       this.titulo = titulo;

   }

    @Override
    public String toString() {
        return Cores.VERMELHO_BRIGHT + "Musica | " +
                "titulo: " + Cores.RESET + titulo + " | " + Cores.VERMELHO_BRIGHT +
                "album: " + Cores.RESET + album + " | " + Cores.RESET + artista;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista){
        this.artista = artista;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
