package org.jukebox;

import java.util.Objects;

public class Song implements Comparable<Song> {

    private final String title,artist,genre,id;
    private final double durationSeconds;
    private final int bpm;

    public Song(String title, String artist, String genre, String id, double durationSeconds, int bpm) {
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.id = id;
        this.durationSeconds = durationSeconds;
        this.bpm = bpm;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getGenre() {
        return genre;
    }

    public String getId() {
        return id;
    }

    public double getDurationSeconds() {
        return durationSeconds;
    }

    public int getBpm() {
        return bpm;
    }

    @Override
    public String toString() {
        return "Song{" +
                "title='" + title + '\'' +
                ", artist='" + artist + '\'' +
                ", genre='" + genre + '\'' +
                ", id='" + id + '\'' +
                ", durationSeconds=" + durationSeconds +
                ", bpm=" + bpm +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Song song = (Song) o;
        return Objects.equals(id, song.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public int compareTo(Song other) {
        return  this.id.compareTo(other.id);
    }
}
