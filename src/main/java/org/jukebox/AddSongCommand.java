package org.jukebox;

import services.ItuneService;

import java.io.IOException;

public class AddSongCommand implements Command {
    ItuneService ituneService = new ItuneService();

    @Override
    public String Key() {
        return "1";
    }

    @Override
    public String description() {
        return "Add a song to Library";
    }

    @Override
    public boolean execute(AppContext ctx) throws IOException, InterruptedException {
        ctx.ui.print("Enter Song name");
        String songName = ctx.ui.promptInput();
        ItunesResponse response = ituneService.fetchAPI(songName);
        Results result = response.getResults().get(0);
        System.out.println(result);
        boolean added = ctx.library.add(new Song(result.getTrackId(),result.getCollectionName(),
                result.getTrackName(), result.getCountry(), result.getArtworkUrl100(),
                result.getPrimaryGenreName(), result.getArtistName(), result.getKind(),result.getTrackTimeMillis()));
        System.out.println(added);
        ctx.ui.print(added?"Song added":"Song NOT added");
        return true;
    }
}
