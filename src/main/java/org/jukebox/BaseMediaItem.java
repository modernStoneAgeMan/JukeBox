package org.jukebox;

abstract class BaseMediaItem implements LibraryItem {
    private final String id, title;
    private final double durationSeconds;

    public BaseMediaItem(String id, String title, double durationSeconds){
        this.id = id;
        this. title = title;
        this.durationSeconds = durationSeconds;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public double getDurationSeconds() {
        return durationSeconds;
    }

    @Override
    public abstract String describe();
}
