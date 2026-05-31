package com.example.demo.repository;

import com.example.demo.model.Artista;
import com.example.demo.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ArtistaRepository extends JpaRepository<Artista, Long> {
    Optional<Artista> findByNomeIgnoreCase(String nomeArtista);

    @Query(value = "SELECT m FROM Artista a JOIN a.musicas m WHERE a = :artista")
    List<Musica> musicasPorArtista(Artista artista);
}
