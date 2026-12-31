package com.ashru.backend.service;

import com.ashru.backend.model.Song;
import com.ashru.backend.repository.SongRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SongService {

    private final SongRepository songRepository;

    public SongService(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    public List<Song> getAllSongs() {
        return songRepository.findAllByOrderByReleaseDateDesc();
    }

    public Song addSong(Song song) {
        return songRepository.save(song);
    }
}