package pairmatching.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PairGroupRepository {
    private static Map<Pair, List<PairCrew>> pairGroup = new HashMap<>();

    // TODO - 존재여부 수정
    public static boolean existPair(Pair newPair) {
        return pairGroup.keySet().stream()
                .anyMatch(pair -> pair.equals(newPair));
    }
}
