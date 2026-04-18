package com.tuempresa.msplaylists.controller;

import com.tuempresa.msplaylists.model.Playlist;
import com.tuempresa.msplaylists.service.PlaylistService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/playlists") // Ruta base del endpoint
public class PlaylistController {

    // Inyectamos el servicio
    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    // Endpoint: GET /playlists
    @GetMapping
    public ResponseEntity<List<Playlist>> listarPlaylists() {
        List<Playlist> listas = playlistService.obtenerTodas();
        return new ResponseEntity<>(listas, HttpStatus.OK); // Retorna HTTP 200
    }

    // Endpoint: POST /playlists
    @PostMapping
    public ResponseEntity<Playlist> crearPlaylist(@RequestBody Playlist playlist) {
        Playlist nuevaPlaylist = playlistService.crearPlaylist(playlist);
        return new ResponseEntity<>(nuevaPlaylist, HttpStatus.CREATED); // Retorna HTTP 201
    }

    // Endpoint: GET /playlists/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Playlist> obtenerPorId(@PathVariable Long id) {
        return playlistService.obtenerPorId(id)
                .map(playlist -> new ResponseEntity<>(playlist, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND)); // Retorna 404 si no existe
    }

    // Endpoint: DELETE /playlists/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPlaylist(@PathVariable Long id) {
        playlistService.eliminarPlaylist(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Retorna HTTP 204
    }
}