package org.jukebox;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    final private String name;
    final private List<Song> entries;

    public Playlist(String name){
        this.name = name;
        entries = new ArrayList<>();
    }

    public boolean addSong(Song song){
        if (song.getId() == null || song.getDurationSeconds() <= 0){
            return false;
        }
        return entries.add(song);
    }

    public boolean removeSong(Song song){
        return entries.remove(song);
    }

    public double totalDurationSeconds(){
        return entries.stream().
                mapToDouble(Song::getDurationSeconds).sum();
    }

    public String getName(){
        return name;
    }

    public boolean removeById(String id){
        return entries.removeIf(song -> song.getId().equals(id));
    }

    public List<Song> getEntries(){
        return entries;
    }

}
