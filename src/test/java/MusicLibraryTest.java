import org.jukebox.MusicLibrary;
import org.jukebox.Song;
import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

public class MusicLibraryTest {

    private Song s1,s2;
    private MusicLibrary musicLibrary;

    @Before
    public void setup(){
        s1 = new Song("Kabhi Kabhi Aditi","Rashid Ali","romantic/pop","4",203.4,95);
        s2 = new Song("Hey Sexy Lady","Shaggy","Reggae/Dancehall","fed",191.4,102);
        musicLibrary = MusicLibrary.INSTANCE;
        musicLibrary.clear();
    }

    @Test
    public void musicLibraryIsSingleton(){
        assertSame(MusicLibrary.INSTANCE,MusicLibrary.INSTANCE);
    }

    @Test
    public void addSongsStoreSong(){
        assertTrue(musicLibrary.addSongs(s1));
        Optional<Song> found = musicLibrary.getById("4");
        assertTrue(found.isPresent());
        assertEquals(s1,found.get());
    }

    @Test
    public void sortSongsByArtist(){
        musicLibrary.addSongs(s1);
        musicLibrary.addSongs(s2);
        musicLibrary.sortSongs("BY_ARTIST");
        List<Song> songs = musicLibrary.getSongs();

        assertEquals("Rashid Ali",songs.get(0).getArtist());
    }
}
