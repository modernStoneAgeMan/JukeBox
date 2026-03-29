package org.jukebox;

public class DeleteSongCommand implements Command{
    @Override
    public String Key() {
        return "2";
    }

    @Override
    public String description() {
        return "Delete a song from library by ID";
    }

    @Override
    public boolean execute(AppContext ctx) {
        ctx.ui.print("Enter Song ID");
        String id = ctx.ui.promptInput();
        boolean removed = ctx.library.removeById(id);
        ctx.ui.print(removed?"Song removed":"No song with that ID");
        return true;
    }
}
