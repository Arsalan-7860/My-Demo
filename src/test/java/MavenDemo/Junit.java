package MavenDemo;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class Junit {

    @Test
    public void testAddition() {

        int result = 10 + 20;

        assertEquals(30, result);
    }
}



