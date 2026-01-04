package pairmatching.domain;

import java.util.*;

public class MissionRepository {
    private static Map<Level, List<String>> missions = new HashMap<>();

    public static void addMission(Level level, String mission) {
        if (missions.containsKey(level)) {
            missions.get(level).add(mission);
            return;
        }
        List<String> list = new ArrayList<>();
        list.add(mission);
        missions.put(level, list);
    }

    public static boolean containsLevel(Level level) {
        return missions.containsKey(level);
    }

    public static boolean containsMission(Level level, String mission) {
        if (!containsLevel(level)) {
            return false;
        }
        List<String> missions = MissionRepository.missions.get(level);
        return missions.contains(mission);
    }
}
