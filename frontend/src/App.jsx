import { useEffect, useState } from "react";
import "./App.css";
import { FaInstagram, FaYoutube, FaFacebookF, FaSpotify, FaApple, FaAmazon, FaMusic } from "react-icons/fa";
import { FaXTwitter } from "react-icons/fa6";
import { SiYoutubemusic } from "react-icons/si";

// Online: VITE_API_URL from hosting settings (backend URL)
// Local : falls back to laptop IP on port 8080, mobile testing still works
const API_URL = import.meta.env.VITE_API_URL || `http://${window.location.hostname}:8080`;

function App() {
  const [songs, setSongs] = useState([]);
  const [sortOrder, setSortOrder] = useState("latest");
  const [selectedSong, setSelectedSong] = useState(null);
  const [activeId, setActiveId] = useState([]);
  const [lastClickedId, setLastClickedId] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    fetch(`${API_URL}/api/songs`)
      .then((res) => res.json())
      .then((data) => { setSongs(data); setLoading(false); })
      .catch(() => { setError("Songs could not be loaded. Please try again in a minute."); setLoading(false); });
  }, []);

  useEffect(() => {
    const cards = document.querySelectorAll(".card");
    if (!cards.length) return;
    const observer = new IntersectionObserver(
      (entries) => {
        setActiveId((prev) => {
          const next = new Set(prev);
          entries.forEach((entry) => {
            const id = Number(entry.target.dataset.id);
            if (entry.isIntersecting) next.add(id);
            else next.delete(id);
          });
          return [...next];
        });
      },
      { rootMargin: "-48% 0px -48% 0px", threshold: 0 }
    );
    cards.forEach((card) => observer.observe(card));
    return () => observer.disconnect();
  }, [songs, sortOrder]);

  useEffect(() => {
    if (!lastClickedId || selectedSong) return;
    const clear = () => setLastClickedId(null);
    window.addEventListener("scroll", clear, { passive: true });
    return () => window.removeEventListener("scroll", clear);
  }, [lastClickedId, selectedSong]);

  const featuredSong = songs.find((song) => song.featured);

  const sortedSongs = [...songs].sort((a, b) =>
    sortOrder === "latest"
      ? new Date(b.releaseDate) - new Date(a.releaseDate)
      : new Date(a.releaseDate) - new Date(b.releaseDate)
  );

  const formatDate = (date) =>
    new Date(date).toLocaleDateString("en-IN", { day: "numeric", month: "short", year: "numeric" });

  const cover = (song, className) =>
    song.coverUrl ? (
      <img src={song.coverUrl} alt={song.title} className={className} />
    ) : (
      <div className={`${className} cover-placeholder`}>
        <span>{song.title.charAt(0)}</span>
      </div>
    );

  if (loading) return <p className="center">Loading songs...</p>;
  if (error) return <p className="center">{error}</p>;

  return (
    <main>
      <header>
        <h1>ASHRU</h1>
        <p className="tagline">Hindi Indie • Writer • Lyricist</p>
        <nav className="socials">
          <a href="https://www.instagram.com/ashrumusic" target="_blank" rel="noreferrer" aria-label="Instagram" title="Instagram"><FaInstagram /></a>
          <a href="https://www.youtube.com/@ashru_music" target="_blank" rel="noreferrer" aria-label="YouTube" title="YouTube"><FaYoutube /></a>
          <a href="https://www.facebook.com/ashrumusic" target="_blank" rel="noreferrer" aria-label="Facebook" title="Facebook"><FaFacebookF /></a>
          <a href="https://x.com/ashrumusic" target="_blank" rel="noreferrer" aria-label="X" title="X"><FaXTwitter /></a>
        </nav>
      </header>

      {featuredSong && (
        <section className="hero glass" onClick={() => setSelectedSong(featuredSong)}>
          {cover(featuredSong, "hero-cover")}
          <div className="hero-text">
            <p className="label">{featuredSong.status} • {formatDate(featuredSong.releaseDate)}</p>
            <h2>{featuredSong.title}</h2>
            <p className="lyric">“{featuredSong.lyricLine}”</p>
            <span className="hero-btn">View song</span>
          </div>
        </section>
      )}

      <section>
        <div className="music-head">
          <h2>Music</h2>
          <div className="toggle glass">
            <button className={sortOrder === "latest" ? "active" : ""} onClick={() => setSortOrder("latest")}>Latest</button>
            <button className={sortOrder === "oldest" ? "active" : ""} onClick={() => setSortOrder("oldest")}>Oldest</button>
          </div>
        </div>

        <div className="grid">
          {sortedSongs.map((song) => (
            <article
              key={song.id}
              data-id={song.id}
              className={`card glass ${(lastClickedId ? lastClickedId === song.id : activeId.includes(song.id)) ? "active-card" : ""}`}
              onClick={() => { setSelectedSong(song); setLastClickedId(song.id); }}
            >
              {cover(song, "cover")}
              <h3>{song.title}</h3>
            </article>
          ))}
        </div>
      </section>

      <section className="listen">
        <h2>Listen Everywhere</h2>
        <nav className="listen-links">
          <a href="https://open.spotify.com/artist/4V0k2cVPfnnEpRnFQMKCOY" target="_blank" rel="noreferrer"><FaSpotify /> {"Spot" + "ify"}</a>
          <a href="https://www.jiosaavn.com/artist/sheik-naseer-songs/q680,KuQ1Gg_" target="_blank" rel="noreferrer"><FaMusic /> {"Jio" + "Saavn"}</a>
          <a href="https://music.youtube.com/@ashru_music" target="_blank" rel="noreferrer"><SiYoutubemusic /> {"YouTube " + "Music"}</a>
          <a href="https://music.apple.com/us/artist/ashru/6773296045" target="_blank" rel="noreferrer"><FaApple /> {"Apple " + "Music"}</a>
          <a href="https://music.amazon.in/artists/B09L823BSC/ashru" target="_blank" rel="noreferrer"><FaAmazon /> {"Amazon " + "Music"}</a>
        </nav>
      </section>

      {selectedSong && (
        <div className="overlay" onClick={() => setSelectedSong(null)}>
          <article className="detail glass" onClick={(e) => e.stopPropagation()}>
            <button className="close" onClick={() => setSelectedSong(null)}>×</button>
            {cover(selectedSong, "detail-cover")}
            <p className="label">{selectedSong.status} • {formatDate(selectedSong.releaseDate)}</p>
            <h2>{selectedSong.title}</h2>
            <p className="lyric">“{selectedSong.lyricLine}”</p>

            <div className="links">
              {selectedSong.spotifyUrl && <a href={selectedSong.spotifyUrl} target="_blank" rel="noreferrer" title={"Spot" + "ify"} aria-label={"Spot" + "ify"}><FaSpotify /></a>}
              {selectedSong.jiosaavnUrl && <a href={selectedSong.jiosaavnUrl} target="_blank" rel="noreferrer" title={"Jio" + "Saavn"} aria-label={"Jio" + "Saavn"}><FaMusic /></a>}
              {selectedSong.youtubeUrl && <a href={selectedSong.youtubeUrl} target="_blank" rel="noreferrer" title={"YouTube " + "Music"} aria-label={"YouTube " + "Music"}><SiYoutubemusic /></a>}
              {selectedSong.appleMusicUrl && <a href={selectedSong.appleMusicUrl} target="_blank" rel="noreferrer" title={"Apple " + "Music"} aria-label={"Apple " + "Music"}><FaApple /></a>}
              {selectedSong.amazonMusicUrl && <a href={selectedSong.amazonMusicUrl} target="_blank" rel="noreferrer" title={"Amazon " + "Music"} aria-label={"Amazon " + "Music"}><FaAmazon /></a>}
              {!selectedSong.spotifyUrl && !selectedSong.jiosaavnUrl && !selectedSong.youtubeUrl && !selectedSong.appleMusicUrl && !selectedSong.amazonMusicUrl && (
                <span className="no-links">{selectedSong.status === "UPCOMING" ? "Pre-save link coming soon" : "Listening links coming soon"}</span>
              )}
            </div>
          </article>
        </div>
      )}

      <footer>ZUVÉ MOTION • Sheik Naseer</footer>
    </main>
  );
}

export default App;