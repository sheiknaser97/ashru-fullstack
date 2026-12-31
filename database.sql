-- =============================================
-- ASHRU Website Database
-- Artist  : ASHRU (Sheik Naseer)
-- Database: ashru_db
-- Table   : songs
-- Purpose : Run this file in MySQL Workbench
--           to recreate the full database
--           with all songs and streaming links
-- =============================================

CREATE DATABASE IF NOT EXISTS ashru_db;
USE ashru_db;

-- Remove old table if it exists
DROP TABLE IF EXISTS songs;

-- Songs table
-- featured = TRUE means the song shows in the hero section
-- status   = RELEASED or UPCOMING
-- Any link column can be NULL if the song is
-- not available on that platform
CREATE TABLE songs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    lyric_line VARCHAR(500),
    status VARCHAR(50) NOT NULL,
    release_date DATE NOT NULL,
    featured BOOLEAN DEFAULT FALSE,
    cover_url VARCHAR(500),
    spotify_url VARCHAR(500),
    jiosaavn_url VARCHAR(500),
    youtube_url VARCHAR(500),
    apple_music_url VARCHAR(500),
    amazon_music_url VARCHAR(500)
);

INSERT INTO songs
(title, lyric_line, status, release_date, featured, cover_url,
 spotify_url, jiosaavn_url, youtube_url, apple_music_url, amazon_music_url)
VALUES

-- Song 1
('A Quiet Wish',
 'Wishing your Special one is always Special',
 'RELEASED',
 '2026-06-03',
 FALSE,
 '/covers/a-quiet-wish.jpg',
 'https://open.spotify.com/track/0MesNreDY3QKmk0rzvLJHL',
 'https://www.jiosaavn.com/song/a-quiet-wish/BzJSXRgAdnk',
 NULL,
 'https://music.apple.com/us/song/a-quiet-wish/6773705837',
 'https://music.amazon.in/tracks/B0H345GYQK'),

-- Song 2
('Still Yours Never Mine',
 'Some people are yours but still not yours',
 'RELEASED',
 '2026-06-24',
 FALSE,
 '/covers/still-yours-never-mine.jpg',
 'https://open.spotify.com/track/4iYrNgXhpkHU9XK4OCuq4r',
 'https://www.jiosaavn.com/song/still-yours-never-mine/OQk8ei1UVlQ',
 NULL,
 'https://music.apple.com/us/album/still-yours-never-mine-single/6781545729',
 'https://music.amazon.in/tracks/B0H5VKDPPB'),

-- Song 3
('Keh Na Paaye',
 'Some feelings are not easy to be expressed',
 'RELEASED',
 '2026-07-25',
 FALSE,
 '/covers/keh-na-paaye.jpg',
 'https://open.spotify.com/track/4hbDwaLzqs4vn19gPD0nLe',
 'https://www.jiosaavn.com/song/keh-na-paaye/ETgsVUBBTWo',
 'https://music.youtube.com/watch?v=ihC8A8IKLtQ',
 NULL,
 'https://music.amazon.in/tracks/B0H9J5JJTG'),

-- Song 4
('Aaj Bhi',
 'Some people may not stay but their memories still haunt',
 'RELEASED',
 '2026-10-15',
 FALSE,
 '/covers/aaj-bhi.jpg',
 'https://open.spotify.com/track/4C487pouTJAC0VcWwIa54L',
 'https://www.jiosaavn.com/song/aaj-bhi/MgQCWk11YB4',
 'https://music.youtube.com/playlist?list=OLAK5uy_lhmHKN-evoJbb7HnWU58mVNqsNVDrFJYw',
 'https://music.apple.com/us/album/aaj-bhi-single/6818748651',
 'https://music.amazon.in/tracks/B0HLN8JNLR'),

-- Song 5, featured in hero section
('KASHISH',
 'Kuch toh hai, jo keh na sakoon',
 'UPCOMING',
 '2027-01-01',
 TRUE,
 '/covers/kashish.png',
 NULL,
 NULL,
 NULL,
 NULL,
 NULL);

-- Check the data
SELECT id, title, status, release_date, featured
FROM songs
ORDER BY release_date DESC;