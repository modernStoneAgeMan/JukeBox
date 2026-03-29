package org.jukebox;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryLibrary implements Library{

    Map<Integer,LibraryItem> itemsById = new HashMap<>();

    @Override
    public boolean add(LibraryItem libraryItem) {
        if (libraryItem.getTrackId() <= 0){
            return false;
        }
        itemsById.putIfAbsent(libraryItem.getTrackId(),libraryItem);
        return true;
    }

    @Override
    public boolean removeById(String id) {
       return itemsById.remove(id) != null;
    }

    @Override
    public Optional<LibraryItem> getById(String id) {
        if (id == null){
            return Optional.empty();
        }
        return Optional.ofNullable(itemsById.get(id));
    }

    @Override
    public List<LibraryItem> find(String keyword) {
        if (keyword == null){
            return List.of();
        }
        return itemsById.values().stream().filter(i->i.getCollectionName().contains(keyword)).toList();
    }

    @Override
    public List<LibraryItem> listAll() {
        return itemsById.values().stream().toList();
    }
}
