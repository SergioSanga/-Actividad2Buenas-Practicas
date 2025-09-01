package model;

import java.util.ArrayList;
import java.util.List;

public class Subject {
    private final String name;
    private final List<Double> scores;

    public Subject(String name) {
        this.name = name;
        this.scores = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Double> getScores() {
        return scores;
    }

    public void addScore(double score) {
        scores.add(score);
    }

    public void updateScore(int index, double newScore) {
        if (index >= 0 && index < scores.size()) {
            scores.set(index, newScore);
        }
    }

    public double getScore(int index) {
        if (index >= 0 && index < scores.size()) {
            return scores.get(index);
        }
        return 0.0;
    }

    @Override
    public String toString() {
        return "Subject{name='" + name + "', scores=" + scores + "}";
    }
}