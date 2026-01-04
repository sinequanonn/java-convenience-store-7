package pairmatching.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PairGroupRepository {
    private static Map<Pair, List<PairCrew>> pairGroup = new HashMap<>();

    public static boolean existPair(Pair newPair) {
        return pairGroup.keySet().stream()
                .anyMatch(pair -> pair.equals(newPair));
    }

    public static List<List<PairCrew>> findAllByLevel(Level level) {
        List<List<PairCrew>> list = new ArrayList<>();
        for (Pair pair : pairGroup.keySet()) {
            if (pair.isSameLevel(level)) {
                list.add(pairGroup.get(pair));
            }
        }
        return list;
    }

    public static void addPairGroup(Pair pair, List<PairCrew> pairCrew) {
        pairGroup.put(pair, pairCrew);
    }

    public static List<PairCrew> findByPair(Pair searchPair) {
        return pairGroup.keySet().stream()
                .filter(pair -> pair.equals(searchPair))
                .map(pair -> pairGroup.get(pair))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("g"));
    }

    public static void reset() {
        pairGroup.clear();
    }
}
