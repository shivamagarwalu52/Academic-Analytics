package model;

import java.util.*;

public class Student extends Person {

    private Map<String, Integer> marks = new LinkedHashMap<>();
    private double total;
    private double percentage;
    private String grade;

    public Student(int rollNo, String name) {
        super(rollNo, name);
    }

    public void addMark(String subject, int mark) {
        marks.put(subject, mark);
    }

    public Map<String, Integer> getMarks() {
        return marks;
    }

    public void calculate() {
        total = marks.values().stream().mapToInt(i -> i).sum();
        percentage = total / marks.size();
    }

    public double getPercentage() {
        return percentage;
    }

    public double getTotal() {
        return total;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getGrade() {
        return grade;
    }
}
