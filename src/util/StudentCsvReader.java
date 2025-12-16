package util;

import model.Student;
import model.Person;
import java.io.*;
import java.util.*;

public class StudentCsvReader extends CsvReader<Student> {

    private List<String> subjectOrder;

    public StudentCsvReader(List<String> subjectOrder) {
        this.subjectOrder = subjectOrder;
    }

    @Override
    public List<Student> read(String marksFile) throws Exception {

        Map<Integer, Student> studentMap = new LinkedHashMap<>();

        /* ---------- READ students.csv ---------- */
        BufferedReader br1 = new BufferedReader(new FileReader("students.csv"));
        String line;

        while ((line = br1.readLine()) != null) {
            String[] d = line.split(",");
            if (d.length != 2) {
                throw new FileFormatException("Invalid students.csv format");
            }

            int roll = Integer.parseInt(d[0].trim());
            String name = d[1].trim();

            studentMap.put(roll, new Student(roll, name));
        }
        br1.close();

        /* ---------- READ marks.csv ---------- */
        BufferedReader br2 = new BufferedReader(new FileReader(marksFile));

        while ((line = br2.readLine()) != null) {
            String[] d = line.split(",");
            int roll = Integer.parseInt(d[0].trim());

            Student s = studentMap.get(roll);
            if (s == null) continue;   // safety check

            for (int i = 0; i < subjectOrder.size(); i++) {
                int mark = Integer.parseInt(d[i + 1].trim());

                if (mark < 0 || mark > 100) {
                    throw new InvalidMarkException("Invalid mark found");
                }
                s.addMark(subjectOrder.get(i), mark);
            }
            s.calculate();
        }
        br2.close();

        return new ArrayList<>(studentMap.values());
    }
}
