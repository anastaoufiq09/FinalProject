package org.example.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Data
@NoArgsConstructor
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    public static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = Util.toTitleCase(assignmentName);
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    public double calcAssignmentAvg() {
        if (scores == null || scores.isEmpty()) return 0.0;
        double sum = 0;
        int count = 0;
        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public void generateRandomScore(int numStudents) {
        scores = new ArrayList<>();
        Random rand = new Random();
        for (int i = 0; i < numStudents; i++) {
            int category = rand.nextInt(11);
            int score;
            if (category == 0) {
                score = rand.nextInt(60);
            } else if (category == 1 || category == 2) {
                score = 60 + rand.nextInt(10);
            } else if (category == 3 || category == 4) {
                score = 70 + rand.nextInt(10);
            } else if (category >= 5 && category <= 8) {
                score = 80 + rand.nextInt(10);
            } else {
                score = 90 + rand.nextInt(11);
            }
            scores.add(score);
        }
    }
}