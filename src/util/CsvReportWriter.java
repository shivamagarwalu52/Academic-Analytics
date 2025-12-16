package util;

import model.*;
import java.io.*;
import java.util.*;

public class CsvReportWriter {

    public static void write(List<Student> students,
                             Map<String, Stats> stats) throws Exception {

        new File("reports").mkdir();
        PrintWriter pw = new PrintWriter("reports/grades.csv");

        // --------- STUDENT RESULTS ---------
        pw.println("Name,Percentage,Grade");

        for (Student s : students) {
            int percent = (int) Math.round(s.getPercentage());
            pw.println(
                    s.getName() + "," +
                    percent + "%," +
                    s.getGrade()
            );
        }

        pw.println();

        // --------- STATISTICS ---------
        for (String sub : stats.keySet()) {
            Stats st = stats.get(sub);
            pw.println("Mean (" + sub + ")," + st.mean);
            pw.println("Median (" + sub + ")," + st.median);
        }

        pw.close();
    }
}
