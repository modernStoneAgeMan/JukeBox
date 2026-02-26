package org.jukebox;

public class PodcastEpisode extends BaseMediaItem {
    private String host,series;
    public PodcastEpisode(String id, String title, double durationSeconds) {
        super(id, title, durationSeconds);
    }

    public String getHost(){
        return host;
    }

    public String getSeries(){
        return series;
    }

    @Override
    public String describe() {
        return "Song{" +
                "title='" + getTitle() + '\'' +
                ", host='" + host + '\'' +
                ", series='" + series + '\'' +
                ", id='" + getId() + '\'' +
                ", durationSeconds=" + getDurationSeconds() +
                '}';
    }
}
