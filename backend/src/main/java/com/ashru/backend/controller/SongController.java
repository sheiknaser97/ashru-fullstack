package com.ashru.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashru.backend.model.Song;
import com.ashru.backend.service.SongService;

@RestController
@RequestMapping("/api/songs")
@CrossOrigin(origins = "*")
public class SongController {

    private final SongService songService;

    // Secret key from environment variable ADMIN_KEY
    // Empty by default, so POST stays blocked until key is set on server
    @Value("${admin.key:}")
    private String adminKey;

    public SongController(SongService songService) {
        this.songService = songService;
    }

    @GetMapping
    public List<Song> getAllSongs() {
        return songService.getAllSongs();
    }

    @PostMapping
    public ResponseEntity<Song> addSong(
            @RequestBody Song song,
            @RequestHeader(value = "X-Admin-Key", required = false) String requestKey) {

        if (adminKey.isBlank() || !adminKey.equals(requestKey)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Song savedSong = songService.addSong(song);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedSong);
    }
}