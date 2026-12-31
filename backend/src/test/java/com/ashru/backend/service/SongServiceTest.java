package com.ashru.backend.service;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ashru.backend.model.Song;
import com.ashru.backend.repository.SongRepository;

@ExtendWith(MockitoExtension.class)
class SongServiceTest {

    // Fake repository, no real database needed
    @Mock
    private SongRepository songRepository;

    // Real service, with fake repository injected
    @InjectMocks
    private SongService songService;

    private Song createSong(String title, String status,
                            LocalDate releaseDate, boolean featured) {
        Song song = new Song();
        song.setTitle(title);
        song.setStatus(status);
        song.setReleaseDate(releaseDate);
        song.setFeatured(featured);
        return song;
    }

    @Test
    void getAllSongs_shouldReturnSongsNewestFirst() {
        // Arrange: prepare fake data, newest first
        Song kashish = createSong("KASHISH", "UPCOMING",
                LocalDate.of(2027, 1, 1), true);
        Song aajBhi = createSong("Aaj Bhi", "RELEASED",
                LocalDate.of(2026, 10, 15), false);

        when(songRepository.findAllByOrderByReleaseDateDesc())
                .thenReturn(List.of(kashish, aajBhi));

        // Act: call the service method
        List<Song> result = songService.getAllSongs();

        // Assert: check the result
        assertEquals(2, result.size());
        assertEquals("KASHISH", result.get(0).getTitle());
        assertEquals("Aaj Bhi", result.get(1).getTitle());
        assertTrue(result.get(0).isFeatured());

        // Verify service actually called the repository
        verify(songRepository).findAllByOrderByReleaseDateDesc();
    }

    @Test
    void getAllSongs_whenNoSongs_shouldReturnEmptyList() {
        when(songRepository.findAllByOrderByReleaseDateDesc())
                .thenReturn(List.of());

        List<Song> result = songService.getAllSongs();

        assertTrue(result.isEmpty());
    }

    @Test
    void addSong_shouldSaveAndReturnSong() {
        Song newSong = createSong("Test Song", "UPCOMING",
                LocalDate.of(2027, 2, 12), false);

        when(songRepository.save(newSong)).thenReturn(newSong);

        Song result = songService.addSong(newSong);

        assertEquals("Test Song", result.getTitle());
        assertEquals("UPCOMING", result.getStatus());
        verify(songRepository).save(newSong);
    }
}