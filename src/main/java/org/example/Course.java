package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
@Getter
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments = new ArrayList<>();
    private List<Student> registeredStudents = new ArrayList<>();

    public static int nextId = 1;

    public boolean isAssignmentWeightValid() {
        int total = 0;

        for (Assignment assignment : assignments) {
            total += assignment.getWeight();
        }

        return total == 100;
    }

    public boolean registerStudent(Student student) {
        registeredStudents.add(student);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);

        return true;
    }

    public int[] calcStudentsAverage() {
       int total = 0;

       for (Assignment assignment : assignments) {
           total += score * assignment.getWeight();
       }

       int[] finalScore = (int) (total / 100);

       return finalScore;
    }

    public boolean addAssignment(String assignementName, double weight) {
        assignements.add(new Assignment(assignementName, weight));
        return true;
    }

    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
    }

    public void displayScores () {

    }



}
