package com.ashru.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "songs")
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private LocalDate releaseDate;
    private String coverUrl;
    private String spotifyUrl;
    private String jiosaavnUrl;
    private String youtubeUrl;
    private String appleMusicUrl;
    private String amazonMusicUrl;
    private String lyricLine;

    @Column(nullable = false)
    private String status;

    private boolean featured;

    public Song() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }

    public String getCoverUrl() { return coverUrl; }
    public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }

    public String getSpotifyUrl() { return spotifyUrl; }
    public void setSpotifyUrl(String spotifyUrl) { this.spotifyUrl = spotifyUrl; }

    public String getJiosaavnUrl() { return jiosaavnUrl; }
    public void setJiosaavnUrl(String jiosaavnUrl) { this.jiosaavnUrl = jiosaavnUrl; }

    public String getYoutubeUrl() { return youtubeUrl; }
    public void setYoutubeUrl(String youtubeUrl) { this.youtubeUrl = youtubeUrl; }

    public String getAppleMusicUrl() { return appleMusicUrl; }
    public void setAppleMusicUrl(String appleMusicUrl) { this.appleMusicUrl = appleMusicUrl; }

    public String getAmazonMusicUrl() { return amazonMusicUrl; }

    public void setAmazonMusicUrl(String amazonMusicUrl) { this.amazonMusicUrl = amazonMusicUrl; }

    public String getLyricLine() { return lyricLine; }
    public void setLyricLine(String lyricLine) { this.lyricLine = lyricLine; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean isFeatured() { return featured; }
    public void setFeatured(boolean featured) { this.featured = featured; }
}