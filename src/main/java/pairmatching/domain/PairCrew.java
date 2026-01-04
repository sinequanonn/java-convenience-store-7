package pairmatching.domain;

import java.util.List;

public class PairCrew {
    private static final int MIN_MATCH_COUNT = 2;

    private List<String> crewNames;

    public PairCrew(List<String> crews) {
        this.crewNames = crews;
    }

    public boolean isAlreadyMatch(List<String> names) {
        long matched = names.stream()
                .filter(this::contains)
                .count();
        return matched >= MIN_MATCH_COUNT;
    }

    public boolean contains(String name) {
        return crewNames.contains(name);
    }

    public List<String> getCrewNames() {
        return crewNames;
    }
}
