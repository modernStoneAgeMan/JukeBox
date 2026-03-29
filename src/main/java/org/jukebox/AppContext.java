package org.jukebox;

import java.util.Map;

public class AppContext {

    public final Library library;
    public final Map<String,Playlist> playlistMap;
    public final ConsoleUI ui;

    public AppContext(Library library,Map<String,Playlist> playlistMap, ConsoleUI ui){
        this.library = library;
        this.playlistMap = playlistMap;
        this.ui = ui;
    }
}
