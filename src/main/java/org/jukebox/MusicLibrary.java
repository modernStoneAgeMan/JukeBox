package org.jukebox;

import java.util.*;

public enum MusicLibrary {
    INSTANCE;
    final List<Song> songs = new ArrayList<>();

    public void clear() {
        songs.clear();
    }

    public boolean addSongs(Song song){
        if (song.getTrackId() != 0|| song.getTrackTimeMillis() <=0){
            return false;
        }
        return songs.add(song);
    }

    public List<Song> getSongs(){
        return new ArrayList<>(songs);
    }

    public boolean removeSong(Song song){
            return songs.remove(song);
    }

    public List<Song> FindSongs(String keyword){
        List<Song> possibleMatches = new ArrayList<>();
        if (!songs.isEmpty()){
            for (Song song: songs) {
                if(song.getCollectionName().toLowerCase().contains(keyword.toLowerCase())){
                     possibleMatches.add(song);
                }
            }
        }
        return possibleMatches;
    }

    public Optional<Song> getById(String id){
        for (Song s:songs) {
            if (Objects.equals(s.getTrackId(), id)){
                return Optional.of(s);
            }
        }
        return Optional.empty();
    }

    public void sortSongs(String sortType){
        switch (sortType.toUpperCase()){
            case "BY_ARTIST"-> songs.sort(SongComparators.BY_ARTIST);
            case "BY_GENRE"-> songs.sort(SongComparators.BY_GENRE);
            case "BY_TITLE"-> songs.sort(SongComparators.BY_TITLE);
            case "BY_DURATION_ASC"-> songs.sort(SongComparators.BY_DURATION_ASC);
            case "BY_DURATION_DESC"-> songs.sort(SongComparators.BY_DURATION_DESC);
            case "BY_ALBUM"-> songs.sort(SongComparators.BY_ALBUM);
            default -> songs.sort(Comparator.naturalOrder());
        }
    }
}
