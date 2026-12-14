package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

@Getter
@Setter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%05d", nextId++);
        this.assignmentName = assignmentName;
        this.scores = new ArrayList<>();
        this.weight = weight;
    }

    public double calcAssignmentAvg() {
        if (scores.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Integer score : scores) {
            if (score != null) {
                total += score;
            }
        }

        return total / scores.size();
    }

    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int number = random.nextInt(11);
            int score;

            if (number == 0) {
                score = random.nextInt(60);
            } else if (number <= 2) {
                score = random.nextInt(60, 70);
            } else if (number <= 4) {
                score = random.nextInt(70, 80);
            } else if (number <= 8) {
                score = random.nextInt(80, 90);
            } else {
                score = random.nextInt(90, 101);
            }

            scores.set(i, score);
        }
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
