package org.jukebox;

abstract class PodcastEpisode extends BaseMediaItem {


    public PodcastEpisode(int trackId, String collectionName, String trackName, String country, String artworkUrl100, String primaryGenreName, String artistName, String kind) {
        super(trackId, collectionName, trackName, country, artworkUrl100, primaryGenreName, artistName, kind);
    }
}
