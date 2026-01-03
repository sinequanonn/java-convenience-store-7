package pairmatching.domain;

import java.util.ArrayList;
import java.util.List;

public class Crews {
    private final Course course;
    private final List<Crew> crews;

    private Crews(Course course, List<Crew> crews) {
        this.course = course;
        this.crews = crews;
    }

    public static Crews of(Course course, List<String> crewNames) {
        List<Crew> newCrew = new ArrayList<>();
        for (String name : crewNames) {
            newCrew.add(new Crew(name));
        }
        return new Crews(course, newCrew);
    }

    public Course getCourse() {
        return course;
    }

    public List<Crew> getCrews() {
        return crews;
    }
}
