import org.example.*;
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

    //class 3
    @Test
    public void testRegisterCourse() {

        Department department = new Department("Computer Science");
        Address address = new Address(123, "Main Street", "Montreal", Address.Province.QC, "H1H1H1");
        Student student = new Student("John Doe", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 101", 3.0, department);

        boolean expected = true;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testRegisterCourseDuplicate() {

        Department department = new Department("Computer Science");
        Address address = new Address(123, "Main Street", "Montreal", Address.Province.QC, "H1H1H1");
        Student student = new Student("John Doe", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 101", 3.0, department);

        student.registerCourse(course);

        boolean expected = false;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expected, result);
    }
    @Test
    public void testDropCourse() {

        Department department = new Department("Computer Science");
        Address address = new Address(123, "Main Street", "Montreal", Address.Province.QC, "H1H1H1");
        Student student = new Student("John Doe", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 101", 3.0, department);

        student.registerCourse(course);

        boolean expected = true;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testDropCourseNotRegistered() {

        Department department = new Department("Computer Science");
        Address address = new Address(123, "Main Street", "Montreal", Address.Province.QC, "H1H1H1");
        Student student = new Student("John Doe", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 101", 3.0, department);

        boolean expected = false;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testToSimplifiedToString() {

        Department department = new Department("Computer Science");
        Address address = new Address(123, "Main Street", "Montreal", Address.Province.QC, "H1H1H1");
        Student student = new Student("John Doe", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 101", 3.0, department);

        String expected = student.getStudentId() + ", John Doe, Computer Science" ;
        String result = student.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testToString() {

        Department department = new Department("Computer Science");
        Address address = new Address(123, "Main Street", "Montreal", Address.Province.QC, "H1H1H1");
        Student student = new Student("John Doe", Student.Gender.MALE, address, department);

        String expected = "Student{" +
                "address=" + address +
                ", studentId='" + student.getStudentId() + '\'' +
                ", studentName='John Doe'" +
                ", gender=MALE" +
                ", department=" + department +
                ", registeredCourses=[]" +
                '}';
        String result = student.toString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testCalcAssignmentAvg() {

        Assignment assignment = new Assignment("Exam01", 30);

        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);

        double expected = 90.0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testCalcAssignmentAvgEmpty() {

        Assignment assignment = new Assignment("Exam01", 30);

        double expected = 0.0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void testToStringAssignment() {

        Assignment assignment =
                new Assignment("Exam01", 30);

        String expected =
                "Assignment{" +
                        "assignmentId='" + assignment.getAssignmentId() + '\'' +
                        ", assignmentName='Exam01'" +
                        ", weight=30.0" +
                        '}';

        String result = assignment.toString();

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
