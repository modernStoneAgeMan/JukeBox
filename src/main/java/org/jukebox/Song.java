package org.jukebox;

import java.util.Objects;

public class Song extends BaseMediaItem implements Comparable<Song> {

    private final int trackTimeMillis;
    public Song(int trackId, String collectionName, String trackName,
                String country, String artworkUrl100,
                String primaryGenreName, String artistName, String kind,int trackTimeMillis) {
        super(trackId, collectionName, trackName,
                country, artworkUrl100,
                primaryGenreName, artistName, kind);
        this.trackTimeMillis = trackTimeMillis;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Song song = (Song) o;
        return getTrackId() == song.getTrackId();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTrackId());
    }

    @Override
    public int compareTo(Song other) {
        if (other == null) return 1;
        return  Integer.compare(this.getTrackId(),other.getTrackId());
    }

    @Override
    public String describe() {
        return "Song{" +
                "title='" + getCollectionName() + '\'' +
                ", artist='" + getArtistName() + '\'' +
                ", genre='" + getPrimaryGenreName() + '\'' +
                ", id='" + getTrackId() + '\'' +
                ", durationSeconds=" + getTrackTimeMillis() +
                '}';
    }

    @Override
    public int getTrackTimeMillis() {
        return trackTimeMillis;
    }
}
