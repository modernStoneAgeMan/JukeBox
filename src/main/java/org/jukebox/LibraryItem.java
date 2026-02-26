package org.jukebox;

public interface LibraryItem {
    public String getId();
    public String getTitle();

    public double getDurationSeconds();

    public String describe();
}
