package org.example;

import java.util.ArrayList;
import java.util.Random;


public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    public static int nextId = 1;

    public double calcAssignmentAvg() {
        ArrayList<Integer> scores1 = new ArrayList<>();
        return scores1;
    }

    public void generateRandomScore() {
        Random random = new Random();

        for (Student student : students) {
            int number = random.nextInt(11);
            int score;

            if (number == 0) {
                score = random.nextInt(60);
            } else if (number == 1 || number == 2) {
                score = random.nextInt(60, 70);
            } else if (number == 3 || number == 4) {
                score = random.nextInt(70, 80);
            } else if (number <= 8) {
                score = random.nextInt(80, 90);
            } else if (number == 9 || number == 10) {
                score = random.nextInt(90, 101);
            }
        }

        student.setScore(score);
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }

}
