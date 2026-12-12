import org.example.Address;
import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

public class MainTest {

    @Test
    public void testIsPostalCodeValid() {
        String input = "A1B2C3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testIsPostalCodeValid2() {
        String input = "ABC123";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testIsPostalCodeValid3() {
        String input = "A1B 2C3";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testIsPostalCodeValid4() {
        String input = "@1B 2C3";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testIsDepartmentNameValid() {
        String input = "Computer Science";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testIsDepartmentNameValid2() {
        String input = "mathematics";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testIsDepartmentNameValid3() {
        String input = "Science!";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testIsDepartmentNameValid4() {
        String input = "Programing101";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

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
