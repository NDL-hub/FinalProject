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
    private List<Integer> finalScores = new ArrayList<>();

    public static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = "C-" + department.getDepartmentName() + "-" + String.format("%02d", nextId++);
        this.courseName = courseName;
        this.credits = credits;
        this.department = department;

    }

    public boolean isAssignmentWeightValid() {
        double total = 0;

        for (Assignment assignment : assignments) {
            total += assignment.getWeight();
        }

        return Math.abs(total - 100) < 0.001;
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

        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {

            double total = 0;

            for (Assignment assignment : assignments) {

                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    total += score * assignment.getWeight();
                }
            }

            averages[i] = (int) (total / 100);
        }

        return averages;
    }

    public boolean addAssignment(String assignmentName, double weight) {
        assignments.add(new Assignment(assignmentName, weight));
        return true;
    }

    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        finalScores.clear();

        for (int average : averages) {
            finalScores.add(average);
        }
    }

    public void displayScores() {

        System.out.println("Course: " + courseName + " (" + courseId + ")");

        // Header row
        System.out.printf("%-20s", "");

        for (Assignment assignment : assignments) {
            System.out.printf("%-15s", assignment.getAssignmentName());
        }

        System.out.printf("%-15s%n", "Final Score");

        int[] finalScores = calcStudentsAverage();

        // Display each student and scores
        for (int i = 0; i < registeredStudents.size(); i++) {

            System.out.printf("%-20s",
                    registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {

                Integer score = assignment.getScores().get(i);

                if (score == null) {
                    System.out.printf("%-15s", "-");
                } else {
                    System.out.printf("%-15d", score);
                }
            }

            System.out.printf("%-15d%n", finalScores[i]);
        }

        // Assignment averages
        System.out.printf("%-20s", "Average");

        for (Assignment assignment : assignments) {

            int total = 0;
            int count = 0;

            for (Integer score : assignment.getScores()) {

                if (score != null) {
                    total += score;
                    count++;
                }
            }

            int average = count == 0 ? 0 : total / count;

            System.out.printf("%-15d", average);
        }

        System.out.println();
    }
}
