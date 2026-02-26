package org.jukebox;

import java.util.List;
import java.util.Optional;

public interface Library {

    boolean add(LibraryItem libraryItem);

    boolean removeById(String id);

    Optional<LibraryItem> getById(String id);

    List<LibraryItem> find(String keyword);

    List<LibraryItem> listAll();
}
