package org.jukebox;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class JukeBoxApp {

    Library library;
    Map<String, Playlist> playlists = new HashMap<>();
    Map<String,Command> commands = new LinkedHashMap<>();
    ConsoleUI consoleUI;

    public JukeBoxApp(Library library, ConsoleUI consoleUI){
        this.library = library;
        this.consoleUI = consoleUI;
        registerCommands();
    }

    private void register(Command cmd){
        commands.put(cmd.Key(),cmd);
    }

    private void registerCommands(){
        register(new AddSongCommand());
        register(new DeleteSongCommand());
        register(new DeleteSongCommand());
        register(new CreatePlaylistCommand());
        register(new AddToPlaylistCommand());
        register(new RemoveFromPlaylistCommand());
        register(new ExitCommand());
    }

    private void printMenu(){
        consoleUI.print("Welcome to the JukeBox, Please make a selection");
        for (Map.Entry<String,Command> c : commands.entrySet()){
            consoleUI.print("Press "+c.getKey()+" to "+c.getValue().description());
        }
    }

    private void runLoop() throws IOException, InterruptedException {
        AppContext ctx = new AppContext(library,playlists,consoleUI);

        boolean running = true;
        while (running){
            printMenu();

            String choice = consoleUI.promptInput().trim();
            Command cmd = commands.get(choice);

            if (cmd == null){
                consoleUI.print("Unknown option. Try again");
                continue;
            }
            running = cmd.execute(ctx);
        }
    }



    public static void main(String[] args) throws IOException, InterruptedException {
        Library library = new InMemoryLibrary();
        ConsoleUI consoleUI = ConsoleUI.getInstance();
        JukeBoxApp jukeBoxApp = new JukeBoxApp(library,consoleUI);
        jukeBoxApp.runLoop();
    }

}