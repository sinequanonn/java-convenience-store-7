package pairmatching.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CrewRepository {
    private static List<Crews> crewsList = new ArrayList<>();

    public static void addCrews(Course course, List<String> names) {
        crewsList.add(Crews.of(course, names));
    }

    public static List<Crews> getCrewsList() {
        return Collections.unmodifiableList(crewsList);
    }
}
