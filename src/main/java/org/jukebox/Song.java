package org.jukebox;

import java.util.Objects;

public class Song extends BaseMediaItem implements Comparable<Song> {

    private final String artist,genre;
    private final int bpm;

    public Song(String title, String artist, String genre, String id, double durationSeconds, int bpm) {
        super(id,title,durationSeconds);
        this.artist = artist;
        this.genre = genre;
        this.bpm = bpm;
    }


    public String getArtist() {
        return artist;
    }

    public String getGenre() {
        return genre;
    }

    public int getBpm() {
        return bpm;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Song song = (Song) o;
        return Objects.equals(getId(), song.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public int compareTo(Song other) {
        return  this.getId().compareTo(other.getId());
    }

    @Override
    public String describe() {
        return "Song{" +
                "title='" + getTitle() + '\'' +
                ", artist='" + artist + '\'' +
                ", genre='" + genre + '\'' +
                ", id='" + getId() + '\'' +
                ", durationSeconds=" + getDurationSeconds() +
                ", bpm=" + bpm +
                '}';
    }
}
