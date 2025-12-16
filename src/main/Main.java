package main;

import model.*;
import service.*;
import util.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter subject order (comma separated):");
        List<String> subjects =
                Arrays.asList(sc.nextLine().split(","));

        StudentCsvReader reader =
                new StudentCsvReader(subjects);

        List<Student> students =
                reader.read("marks.csv");

        GradePolicy gradePolicy = new DefaultGradePolicy();
        for (Student s : students)
            s.setGrade(gradePolicy.grade(s.getPercentage()));

        AnalyticsService analytics =
                new AnalyticsServiceImpl();

        analytics.rankStudents(students);

        Map<String, Stats> stats =
                analytics.calculateStats(students);

        CsvReportWriter.write(students, stats);

        System.out.println("\nReport generated → reports/grades.csv");
    }
}
