package org.jukebox;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Results {

    private String wrapperType,kind,artistName,collectionName,
            trackName,collectionCensoredName,trackCensoredName,artistViewUrl,
            collectionViewUrl,trackViewUrl,previewUrl,artworkUrl100,releaseDate,country,primaryGenreName;
    private int artistId,collectionId,trackId,trackCount,
            trackNumber,trackTimeMillis;

    private boolean isStreamable;

    public Results(){}

    public Results(@JsonProperty("wrapperType")String wrapperType, @JsonProperty("kind")String kind, @JsonProperty("artistName")String artistName, @JsonProperty("collectionName")String collectionName,
                   @JsonProperty("trackName")String trackName, @JsonProperty("collectionCensoredName")String collectionCensoredName, @JsonProperty("trackCensoredName")String trackCensoredName, @JsonProperty("artistViewUrl")String artistViewUrl,
                   @JsonProperty("collectionViewUrl")String collectionViewUrl, @JsonProperty("trackViewUrl")String trackViewUrl, @JsonProperty("previewUrl")String previewUrl, @JsonProperty("artworkUrl100")String artworkUrl100,
                   @JsonProperty("releaseDate")String releaseDate, @JsonProperty("country")String country, @JsonProperty("primaryGenreName")String primaryGenreName, @JsonProperty("artistId")int artistId, @JsonProperty("collectionId")int collectionId,
                   @JsonProperty("trackId")int trackId, @JsonProperty("trackCount")int trackCount, @JsonProperty("trackNumber")int trackNumber,
                   @JsonProperty("trackTimeMillis")int trackTimeMillis, @JsonProperty("isStreamable")boolean isStreamable) {
        this.wrapperType = wrapperType;
        this.kind = kind;
        this.artistName = artistName;
        this.collectionName = collectionName;
        this.trackName = trackName;
        this.collectionCensoredName = collectionCensoredName;
        this.trackCensoredName = trackCensoredName;
        this.artistViewUrl = artistViewUrl;
        this.collectionViewUrl = collectionViewUrl;
        this.trackViewUrl = trackViewUrl;
        this.previewUrl = previewUrl;
        this.artworkUrl100 = artworkUrl100;
        this.releaseDate = releaseDate;
        this.country = country;
        this.primaryGenreName = primaryGenreName;
        this.artistId = artistId;
        this.collectionId = collectionId;
        this.trackId = trackId;
        this.trackCount = trackCount;
        this.trackNumber = trackNumber;
        this.trackTimeMillis = trackTimeMillis;
        this.isStreamable = isStreamable;
    }

    public String getWrapperType() {
        return wrapperType;
    }

    public String getKind() {
        return kind;
    }

    public String getArtistName() {
        return artistName;
    }

    public String getCollectionName() {
        return collectionName;
    }

    public String getTrackName() {
        return trackName;
    }

    public String getCollectionCensoredName() {
        return collectionCensoredName;
    }

    public String getTrackCensoredName() {
        return trackCensoredName;
    }

    public String getArtistViewUrl() {
        return artistViewUrl;
    }

    public String getCollectionViewUrl() {
        return collectionViewUrl;
    }

    public String getTrackViewUrl() {
        return trackViewUrl;
    }

    public String getPreviewUrl() {
        return previewUrl;
    }

    public String getArtworkUrl100() {
        return artworkUrl100;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public String getCountry() {
        return country;
    }

    public String getPrimaryGenreName() {
        return primaryGenreName;
    }

    public int getArtistId() {
        return artistId;
    }

    public int getCollectionId() {
        return collectionId;
    }

    public int getTrackId() {
        return trackId;
    }

    public int getTrackCount() {
        return trackCount;
    }

    public int getTrackNumber() {
        return trackNumber;
    }

    public int getTrackTimeMillis() {
        return trackTimeMillis;
    }

    public boolean isStreamable() {
        return isStreamable;
    }

    @Override
    public String toString() {
        return "results{" +
                "wrapperType='" + wrapperType + '\'' +
                ", kind='" + kind + '\'' +
                ", artistName='" + artistName + '\'' +
                ", collectionName='" + collectionName + '\'' +
                ", trackName='" + trackName + '\'' +
                ", collectionCensoredName='" + collectionCensoredName + '\'' +
                ", trackCensoredName='" + trackCensoredName + '\'' +
                ", artistViewUrl='" + artistViewUrl + '\'' +
                ", collectionViewUrl='" + collectionViewUrl + '\'' +
                ", trackViewUrl='" + trackViewUrl + '\'' +
                ", previewUrl='" + previewUrl + '\'' +
                ", artworkUrl100='" + artworkUrl100 + '\'' +
                ", releaseDate='" + releaseDate + '\'' +
                ", country='" + country + '\'' +
                ", primaryGenreName='" + primaryGenreName + '\'' +
                ", artistId=" + artistId +
                ", collectionId=" + collectionId +
                ", trackId=" + trackId +
                ", trackCount=" + trackCount +
                ", trackNumber=" + trackNumber +
                ", trackTimeMillis=" + trackTimeMillis +
                ", isStreamable=" + isStreamable +
                '}';
    }
}
