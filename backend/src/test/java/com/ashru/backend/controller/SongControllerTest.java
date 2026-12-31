package com.ashru.backend.controller;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.ashru.backend.model.Song;
import com.ashru.backend.service.SongService;

// Loads only the web layer, no database, no full server
@WebMvcTest(SongController.class)
class SongControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // Fake service, controller uses this instead of real one
    @MockitoBean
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
    void getAllSongs_shouldReturn200AndSongList() throws Exception {
        // Arrange
        Song kashish = createSong("KASHISH", "UPCOMING",
                LocalDate.of(2027, 1, 1), true);
        Song aajBhi = createSong("Aaj Bhi", "RELEASED",
                LocalDate.of(2026, 10, 15), false);

        when(songService.getAllSongs())
                .thenReturn(List.of(kashish, aajBhi));

        // Act and Assert
        mockMvc.perform(get("/api/songs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].title").value("KASHISH"))
                .andExpect(jsonPath("$[0].status").value("UPCOMING"))
                .andExpect(jsonPath("$[0].featured").value(true))
                .andExpect(jsonPath("$[1].title").value("Aaj Bhi"));
    }

    @Test
    void getAllSongs_whenNoSongs_shouldReturn200AndEmptyList() throws Exception {
        when(songService.getAllSongs()).thenReturn(List.of());

        mockMvc.perform(get("/api/songs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }
}