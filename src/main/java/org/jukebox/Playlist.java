package org.jukebox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Playlist {
    final private String name;
    final private List<LibraryItem> entries;

    public Playlist(String name){
        this.name = name;
        entries = new ArrayList<>();
    }

    public boolean addSong(LibraryItem item){
        if (item.getTrackId() <=0){
            return false;
        }
        return entries.add(item);

    }

    public double totalDurationSeconds(){
        return entries.stream().
                mapToDouble(LibraryItem::getTrackTimeMillis).sum();
    }

    public String getName(){
        return name;
    }

    public boolean removeById(int id){
        return entries.removeIf(song -> song.getTrackId() == id);
    }

    public List<LibraryItem> getEntries(){
        return Collections.unmodifiableList(entries);
    }

}
