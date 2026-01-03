package pairmatching.domain;

import java.util.List;

public class Crews {
    private final Course course;
    private final List<Crew> crews;

    private Crews(Course course, List<Crew> crews) {
        this.course = course;
        this.crews = crews;
    }

    public static Crews of(Course course, List<Crew> crews) {
        return new Crews(course, crews);
    }
}
