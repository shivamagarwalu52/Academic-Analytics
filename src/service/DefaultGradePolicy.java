package service;
public class DefaultGradePolicy implements GradePolicy {

    @Override
    public String grade(double p) {
        if (p >= 90) return "A";
        if (p >= 75) return "B";
        if (p >= 60) return "C";
        return "D";
    }
}
