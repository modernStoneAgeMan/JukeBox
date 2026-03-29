import org.jukebox.Song;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class SongTest {

    private Song s1,s2;

    @Before
    public void setup(){
        s1 = new Song("Kabhi Kabhi Aditi","Rashid Ali","romantic/pop","4",203.4,95);
        s2 = new Song("Hey Sexy Lady","Shaggy","Reggae/Dancehall","fed",191.4,102);
    }

    @Test
    public void equalsReflexive(){
        assertEquals(s1,s1);
    }

    @Test
    public void checkSongsAreNotSameIfIdIsDifferent(){
        assertNotEquals(s1, s2);
    }
    @Test
    public void checkSongsAreSameWhenIdSame(){
        Song s1copyOtherFields = new Song("Kabhi Kabhi",
                "Rashid",
                "pop",
                "4",20.4
                ,90);

        assertEquals(s1,s1copyOtherFields);
    }
    @Test
    public void hashCodeMatchesWhenIdIsSame(){
        Song s1copyOtherFields = new Song("Kabhi Kabhi",
                "Rashid",
                "pop",
                "4",20.4
                ,90);
        assertEquals(s1.hashCode(),s1copyOtherFields.hashCode());
        assertEquals(s1,s1copyOtherFields);
    }

    @Test
    public void equalsWithNullIsFalse(){
        assertNotEquals(s1,null);
    }

    @Test
    public void equalsWithRandomValue(){
        assertNotEquals(s1,"4");
    }

    @Test
    public void gettersReturnConstructorValues(){
        assertEquals("Kabhi Kabhi Aditi",s1.getCollectionName());
        assertEquals("Rashid Ali",s1.getArtist());
        assertEquals("romantic/pop",s1.getGenre());
        assertEquals("4",s1.getTrackId());
        assertEquals(203.4,s1.getDurationSeconds(),0.0001);
        assertEquals(95,s1.getBpm());
    }


}
