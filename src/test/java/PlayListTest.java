import org.jukebox.LibraryItem;
import org.jukebox.Playlist;
import org.jukebox.Song;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class PlayListTest {
    private Song s1,s2;
    private Playlist playlist;

    @Before
    public void setup(){
        s1 = new Song(1442164847,"Rashid Ali","romantic/pop","4",203.4,95);
        s2 = new Song("Hey Sexy Lady","Shaggy","Reggae/Dancehall","fed",191.4,102);
        playlist = new Playlist("Playlist1");
    }

    @Test
    public void addSongToPlayList(){
        assertTrue(playlist.addSong(s1));
    }

    @Test
    public void checkNameOfPlayList(){
        assertEquals("Playlist1",playlist.getName());
    }

    @Test
    public void getTotalDuration(){
        playlist.addSong(s1);
        playlist.addSong(s2);
        assertEquals(394.8,playlist.totalDurationSeconds(),0.001);
    }

    @Test
    public void removeSongFromPlaylist(){
        playlist.addSong(s1);
        playlist.addSong(s2);
        assertTrue(playlist.removeById("fed"));
        assertEquals(1,playlist.getEntries().size());
        assertFalse(playlist.getEntries().contains(s2));
    }

    @Test
    public void checkReturnedEntries(){
        List<LibraryItem> songs = new ArrayList<>();
        songs.add(s1);
        songs.add(s2);
        playlist.addSong(s1);
        playlist.addSong(s2);
        assertEquals(songs,playlist.getEntries());
    }
}
