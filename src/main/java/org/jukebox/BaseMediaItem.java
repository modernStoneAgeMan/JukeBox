package org.jukebox;

abstract class BaseMediaItem implements LibraryItem {
    private final String collectionName,primaryGenreName,artistName,kind,trackName,country,artworkUrl100;
    private final int trackId;

    public BaseMediaItem(int trackId, String collectionName,String trackName,String country,String artworkUrl100,
                         String primaryGenreName,String artistName,String kind){
        this.trackId = trackId;
        this.collectionName = collectionName;
        this.trackName = trackName;
        this.country = country;
        this.artworkUrl100 = artworkUrl100;
        this.primaryGenreName = primaryGenreName;
        this.artistName = artistName;
        this.kind = kind;
    }

    @Override
    public int getTrackId() {
        return trackId;
    }

    @Override
    public String getCollectionName() {
        return collectionName;
    }

    @Override
    public String getPrimaryGenreName(){
        return primaryGenreName;
    }

    @Override
    public String getArtistName(){
        return artistName;
    }

    @Override
    public String getKind(){
        return kind;
    }
    @Override
    public String getTrackName(){
        return trackName;
    }

    @Override
    public String getCountry(){
        return country;
    }

    @Override
    public String getArtworkUrl100(){
        return artworkUrl100;
    }


}
