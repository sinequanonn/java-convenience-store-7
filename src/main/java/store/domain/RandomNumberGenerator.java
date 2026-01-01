package store.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class RandomNumberGenerator {

    public int generate() {
        return Randoms.pickNumberInList(List.of(500, 100, 50, 10));
    }
}
