package pairmatching.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class NameShuffler {
    public List<String> shuffle(List<String> names) {
        return Randoms.shuffle(names);
    }
}
