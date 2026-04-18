package com.tuempresa.msplaylists.repository;

import com.tuempresa.msplaylists.model.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    // Spring Boot crea la consulta SQL automáticamente por el nombre del método
    List<Playlist> findByIdUsuario(Long idUsuario);
}