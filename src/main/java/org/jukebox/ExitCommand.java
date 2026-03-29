package org.jukebox;

public class ExitCommand implements Command{
    @Override
    public String Key() {
        return "0";
    }

    @Override
    public String description() {
        return "Exit";
    }

    @Override
    public boolean execute(AppContext ctx) {
        ctx.ui.print("Goodbye");
        return false;
    }
}
