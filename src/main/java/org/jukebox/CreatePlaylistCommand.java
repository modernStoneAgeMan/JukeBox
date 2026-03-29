package org.jukebox;

public class CreatePlaylistCommand implements Command{
    @Override
    public String Key() {
        return "3";
    }

    @Override
    public String description() {
        return "Create a playlist";
    }

    @Override
    public boolean execute(AppContext ctx) {
        ctx.ui.print("Enter PlayListName");
        String name = ctx.ui.promptInput();

        String k = name.toLowerCase().trim();
        if (ctx.playlistMap.containsKey(k)){
            ctx.ui.print("PlayList already exists");
            return true;
        }

        ctx.playlistMap.put(k,new Playlist(k));
        ctx.ui.print("Created playlist: "+k);
        return true;
    }
}
