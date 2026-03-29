package org.jukebox;

import java.io.IOException;

public interface Command {

    String Key();
    String description();
    boolean execute(AppContext ctx) throws IOException, InterruptedException;
}
