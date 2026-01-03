package pairmatching.service;

import pairmatching.domain.Pair;
import pairmatching.domain.PairGroupRepository;

public class PairMatchingService {
    public boolean checkExistPair(Pair pair) {
        return PairGroupRepository.existPair(pair);
    }
}
