package org.jukebox;

import services.ItuneService;

import java.io.IOException;
import java.util.Map;

public class AddToPlaylistCommand implements Command {

    ItuneService ituneService = new ItuneService();
    @Override
    public String Key() {
        return "4";
    }

    @Override
    public String description() {
        return "Add a song to a playlist";
    }

    @Override
    public boolean execute(AppContext ctx) throws IOException, InterruptedException {
        ctx.ui.print("You have following Playlists: ");
        for (Map.Entry<String,Playlist> e:ctx.playlistMap.entrySet()){
            System.out.println("-"+e.getKey());
        }
        ctx.ui.print("Enter playList name");
        String name = ctx.ui.promptInput();
        Playlist playlist = ctx.playlistMap.get(name.toLowerCase().trim());

        if (playlist == null){
            ctx.ui.print("No playlist found");
            return true;
        }

        ctx.ui.print("Enter Song name");
        String songName = ctx.ui.promptInput();
        ItunesResponse response = ituneService.fetchAPI(songName);
        Results result = response.getResults().get(0);
        System.out.println(result);
        boolean added = playlist.addSong(new Song(result.getTrackId(),result.getCollectionName(),
                result.getTrackName(), result.getCountry(), result.getArtworkUrl100(),
                result.getPrimaryGenreName(), result.getArtistName(), result.getKind(),result.getTrackTimeMillis()));
        System.out.println(added);
        ctx.ui.print(added? result.getCollectionName() + " by "+ result.getArtistName()+" added to playlist":"song invalid; not added");
        return true;
    }

}
