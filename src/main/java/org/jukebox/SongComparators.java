package org.jukebox;

import java.util.Comparator;

public class SongComparators {

    public static final Comparator<Song> BY_ARTIST=
            Comparator.comparing(Song::getArtistName).
            thenComparing(Song::getTrackId);

    public static final Comparator<Song> BY_GENRE =
            Comparator.comparing(Song::getPrimaryGenreName).
                    thenComparing(Song::getTrackId);

    public static final Comparator<Song> BY_DURATION_DESC =
            Comparator.comparing(Song::getTrackTimeMillis)
                    .reversed().thenComparing(Song::getTrackId);

    public static final Comparator<Song> BY_DURATION_ASC =
            Comparator.comparing(Song::getTrackTimeMillis).
                    thenComparing(Song::getTrackId);

    public static final Comparator<Song> BY_ALBUM =
            Comparator.comparing(Song::getCollectionName).
                    thenComparing(Song::getTrackId);

    public static final Comparator<Song> BY_TITLE =
            Comparator.comparing(Song::getTrackName).
                    thenComparing(Song::getTrackId);

}
