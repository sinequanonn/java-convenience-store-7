package pairmatching.domain;

import pairmatching.exception.ErrorMessage;

import java.util.*;

public class CrewRepository {
    private static Map<Course, Crews> crews = new HashMap<>();

    public static void addCrews(Course course, List<String> names) {
        crews.put(course, Crews.of(names));
    }

    public static Crews findByCourse(Course course) {
        return crews.get(course);
    }
}
