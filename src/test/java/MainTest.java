import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

public class MainTest {

    @Test
    public void testToTitleCase1() {
        String input = "yi wang";
        String expected = "Yi Wang";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testToTitleCase2() {
        String input = "computer science and math";
        String expected = "Computer Science And Math";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testToTitleCase3() {
        String input = "FiNal PROject";
        String expected = "Final Project";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

}
