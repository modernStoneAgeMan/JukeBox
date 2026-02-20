package org.jukebox;

import java.util.Comparator;

public class SongComparators {

    public static final Comparator<Song> BY_ARTIST=
            Comparator.comparing(Song::getArtist).
            thenComparing(Song::getId);

    public static final Comparator<Song> BY_GENRE =
            Comparator.comparing(Song::getGenre).
                    thenComparing(Song::getId);

    public static final Comparator<Song> BY_DURATION_DESC =
            Comparator.comparing(Song::getDurationSeconds)
                    .reversed().thenComparing(Song::getId);

    public static final Comparator<Song> BY_DURATION_ASC =
            Comparator.comparing(Song::getDurationSeconds).
                    thenComparing(Song::getId);

    public static final Comparator<Song> BY_TITLE =
            Comparator.comparing(Song::getTitle).
                    thenComparing(Song::getId);

}
