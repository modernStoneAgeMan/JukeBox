package org.jukebox;

import java.util.HashMap;
import java.util.Map;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class JukeBoxApp {

    Library library;
    Map<String, Playlist> playlists = new HashMap<>();
    Map<String,Command> commands = new HashMap<>();
    ConsoleUI consoleUI;

    public JukeBoxApp(Library library, ConsoleUI consoleUI){
        this.library = library;
        this.consoleUI = consoleUI;
    }

    private void runLoop() {
        boolean running = true;

        while (running) {
            consoleUI.print("Welcome to the JukeBox, Please make a selection");
            consoleUI.print("Press 1 to add a song to library");
            consoleUI.print("Press 2 to delete a song from library");
            consoleUI.print("Press 3 to create a playlist");
            consoleUI.print("Press 4 to add a song to playlist");
            consoleUI.print("Press 5 to delete a song from playlist");
            consoleUI.print("Press 0 to EXIT!");

            int choice = Integer.parseInt(consoleUI.promptInput());

            switch (choice) {
                case 1 -> {
                    consoleUI.print("Enter Song details comma seperated");
                    Song song = consoleUI.promptSong();
                    library.add(song);
                }
                case 2 -> {
                    consoleUI.print("Enter Song ID");
                    String id = consoleUI.promptInput();
                    library.removeById(id);
                    System.out.println("Song removed");

                }
                case 3 -> {
                    consoleUI.print("Enter PlayListName");
                    String name = consoleUI.promptInput();
                    playlists.put(name, new Playlist(name.trim().toLowerCase()));
                    System.out.println(name + " playlist has been created");
                }
                case 4 -> {
                    consoleUI.print("You have following Playlists");
                    for (Map.Entry<String, Playlist> map : playlists.entrySet()) {
                        System.out.println(map.getKey());
                    }
                    // fix logic for searching song with ID and adding to playlist and library
                    consoleUI.print("Please enter name of playlist, where you want to add song");
                    String name = consoleUI.promptInput();
                    consoleUI.print("Enter Song details comma seperated");
                    Song song = consoleUI.promptSong();
                    Playlist playlist = playlists.get(name.trim().toLowerCase());
                    if (playlist != null) {
                        playlist.addSong(song);
                    } else System.out.println("No playlist");

                }
                case 5 -> {
                    consoleUI.print("You have following Playlists");
                    for (Map.Entry<String, Playlist> map : playlists.entrySet()) {
                        System.out.println(map.getKey());
                    }
                    consoleUI.print("Please enter name of playlist, where you want delete the song");
                    String name = consoleUI.promptInput();
                    Playlist playlist = playlists.get(name.trim().toLowerCase());
                    consoleUI.print("Enter song ID");
                    String id = consoleUI.promptInput();
                    playlist.removeById(id);
                }
                case 0 -> {
                    System.out.println("Goodbye");
                    running = false;
                }
                default -> System.out.println("Please use one of following option");
            }
        }
    }

    public static void main(String[] args) {
        Library library = new InMemoryLibrary();
        ConsoleUI consoleUI = ConsoleUI.getInstance();
        JukeBoxApp jukeBoxApp = new JukeBoxApp(library,consoleUI);
        jukeBoxApp.runLoop();

    }

}