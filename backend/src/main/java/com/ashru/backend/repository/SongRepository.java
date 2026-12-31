package com.ashru.backend.repository;

import com.ashru.backend.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SongRepository extends JpaRepository<Song, Long> {
    List<Song> findByStatusOrderByReleaseDateDesc(String status);
    List<Song> findAllByOrderByReleaseDateDesc();
}