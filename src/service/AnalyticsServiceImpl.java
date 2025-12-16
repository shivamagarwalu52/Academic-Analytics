package service;

import model.*;
import java.util.*;

public class AnalyticsServiceImpl implements AnalyticsService {

    @Override
    public void rankStudents(List<Student> students) {
        Collections.sort(students,
                (a, b) -> Double.compare(b.getPercentage(), a.getPercentage()));
    }

    @Override
    public Map<String, Stats> calculateStats(List<Student> students) {

        Map<String, Stats> statsMap = new LinkedHashMap<>();
        Set<String> subjects = students.get(0).getMarks().keySet();

        for (String sub : subjects) {

            List<Integer> values = new ArrayList<>();
            for (Student s : students)
                values.add(s.getMarks().get(sub));

            Collections.sort(values);

            double mean = values.stream()
                    .mapToInt(i -> i)
                    .average().orElse(0);

            double median;
            int n = values.size();
            if (n % 2 == 0)
                median = (values.get(n / 2 - 1) + values.get(n / 2)) / 2.0;
            else
                median = values.get(n / 2);

            statsMap.put(sub, new Stats(mean, median));
        }
        return statsMap;
    }
}
