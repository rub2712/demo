import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class tinhtongTest {
    public tinhtong tinhtong;

    @BeforeEach
    public void setup(){
        tinhtong = new tinhtong();
    }

    @Test
    public void HL_bien1(){
        int mongmuon = tinhtong.tinhtong(new int[]{1});
        int thucte = 1;
        assertEquals(mongmuon, thucte);
    }

    @Test
    public void HL_bien1000() {
        int mongmuon = tinhtong.tinhtong(new int[]{1000});
        int thucte = 1000;
        assertEquals(mongmuon, thucte);
    }

    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, () -> tinhtong.tinhtong(new int[]{0}));
    }

    @Test
    public void KHL_bien1001(){
        assertThrows(IllegalArgumentException.class, () -> tinhtong.tinhtong(new int[]{1001}));
    }
}
