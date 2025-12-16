package service;

import model.*;
import java.util.*;

public interface AnalyticsService {
    void rankStudents(List<Student> students);
    Map<String, Stats> calculateStats(List<Student> students);
}
