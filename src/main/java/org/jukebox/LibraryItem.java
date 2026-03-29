package org.jukebox;

public interface LibraryItem {
    public int getTrackId();
    public String getCollectionName();

    public String getKind();

    public String getTrackName();
    public String getCountry();
    public String getArtworkUrl100();

    public String getPrimaryGenreName();
    public String getArtistName();
    public String describe();

    public int getTrackTimeMillis();
}
