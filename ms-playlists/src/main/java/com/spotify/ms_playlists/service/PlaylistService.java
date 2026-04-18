package com.tuempresa.msplaylists.service;

import com.tuempresa.msplaylists.model.Playlist;
import com.tuempresa.msplaylists.repository.PlaylistRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlaylistService {

    // Inyectamos el repositorio
    private final PlaylistRepository playlistRepository;

    public PlaylistService(PlaylistRepository playlistRepository) {
        this.playlistRepository = playlistRepository;
    }

    // Método para crear (POST)
    public Playlist crearPlaylist(Playlist playlist) {
        return playlistRepository.save(playlist);
    }

    // Método para buscar todas (GET)
    public List<Playlist> obtenerTodas() {
        return playlistRepository.findAll();
    }

    // Método para buscar por ID (GET)
    public Optional<Playlist> obtenerPorId(Long id) {
        return playlistRepository.findById(id);
    }

    // Método para eliminar (DELETE)
    public void eliminarPlaylist(Long id) {
        playlistRepository.deleteById(id);
    }
}