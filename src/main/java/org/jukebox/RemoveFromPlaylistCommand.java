package org.jukebox;

import java.util.Map;

public class RemoveFromPlaylistCommand implements Command{
    @Override
    public String Key() {
        return "5";
    }

    @Override
    public String description() {
        return "Delete a song from a playlist by ID";
    }

    @Override
    public boolean execute(AppContext ctx) {
        ctx.ui.print("You have following Playlists:");
        for (Map.Entry<String,Playlist > e: ctx.playlistMap.entrySet()){
            System.out.println("-"+e.getKey());
        }
        ctx.ui.print("Enter Playlist name:");
        String name = ctx.ui.promptInput();
        Playlist playlist = ctx.playlistMap.get(name.toLowerCase().trim());

        if (playlist ==null){
            ctx.ui.print("No playlist found");
            return true;
        }
        ctx.ui.print("Enter Song ID");
        int id = Integer.parseInt(ctx.ui.promptInput());
        boolean removed = playlist.removeById(id);
        ctx.ui.print(removed?"Removed from PlayList": "Song not found");
        return true;
    }
}
