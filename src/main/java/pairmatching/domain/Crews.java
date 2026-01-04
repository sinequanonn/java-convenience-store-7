package pairmatching.domain;

import java.util.ArrayList;
import java.util.List;

public class Crews {
    private final List<Crew> crews;

    private Crews(List<Crew> crews) {
        this.crews = crews;
    }

    public static Crews of(List<String> crewNames) {
        List<Crew> newCrew = new ArrayList<>();
        for (String name : crewNames) {
            newCrew.add(new Crew(name));
        }
        return new Crews(newCrew);
    }

    public List<String> getCrewNames() {
        return crews.stream()
                .map(Crew::getName)
                .toList();
    }
}
