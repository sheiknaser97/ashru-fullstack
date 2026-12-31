# ASHRU - Official Artist Website

Full-stack artist website for ASHRU (Sheik Naseer),
Hindi Indie writer and lyricist.

The website shows all released and upcoming songs
with cover art, lyric lines, and direct streaming
links for Spotify, JioSaavn, YouTube Music,
Apple Music, and Amazon Music.

## Live Demo

- Website: https://ashrumusic.vercel.app
- Backend API: https://ashru-api.onrender.com/api/songs

Note: Backend is on a free tier and may take
about a minute to wake up on first visit.

## Deployment

- Frontend: Vercel
- Backend : Render (Docker)
- Database: TiDB Cloud (MySQL compatible)

## Tech Stack

- Frontend: React (Vite), react-icons
- Backend : Java, Spring Boot, Spring Data JPA
- Database: MySQL

## Project Structure

    ashru-fullstack/
    ├── frontend/        React app
    │   ├── public/covers/   Song cover images
    │   └── src/             App.jsx, App.css
    ├── backend/         Spring Boot app
    │   └── src/main/java/   Entity, Repository,
    │                        Service, Controller
    └── database.sql     Full database script

## Features

- Featured song hero section for the latest
  or upcoming release
- Music grid with Latest / Oldest sorting
- Song detail view with cover, lyric line,
  release date, and streaming platform icons
- Listen Everywhere section with artist
  profile links on all platforms
- Mobile responsive with scroll highlighting
- Glossy minimal dark design

## How To Run Locally

### 1. Database
Open MySQL Workbench and run `database.sql`.
This creates the `ashru_db` database and the
`songs` table with all songs.

### 2. Backend
Open the `backend` folder in IntelliJ.
Create `src/main/resources/application.properties`:

    spring.datasource.url=jdbc:mysql://localhost:3306/ashru_db
    spring.datasource.username=root
    spring.datasource.password=YOUR_PASSWORD
    spring.jpa.hibernate.ddl-auto=update
    server.port=8080

Run the main application class.
API will be available at:
`http://localhost:8080/api/songs`

### 3. Frontend
    cd frontend
    npm install
    npm run dev -- --host

Open `http://localhost:5173` in the browser.

## API

- `GET /api/songs` - Get all songs,
  newest release first
- `POST /api/songs` - Add a new song

## Artist Links

- Instagram: https://www.instagram.com/ashrumusic
- YouTube: https://www.youtube.com/@ashru_music
- Spotify: https://open.spotify.com/artist/4V0k2cVPfnnEpRnFQMKCOY

## Credit

ZUVÉ MOTION - Sheik Naseer