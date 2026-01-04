package pairmatching.service;

import pairmatching.domain.*;
import pairmatching.utils.InputConverter;
import pairmatching.utils.Validator;

import java.util.ArrayList;
import java.util.List;

public class PairMatchingService {
    private final NameShuffler nameShuffler;

    public PairMatchingService(NameShuffler nameShuffler) {
        this.nameShuffler = nameShuffler;
    }

    public boolean checkExistPair(Pair pair) {
        return PairGroupRepository.existPair(pair);
    }

    public Pair createPair(String input) {
        List<String> list = InputConverter.convertStrToCourseLevelMission(input);
        Validator.validateInputSize(list);
        Validator.validateCourseName(list.get(0));
        Course course = Course.of(list.get(0));
        Validator.validateLevelName(list.get(1));
        Level level = Level.of(list.get(1));
        Validator.validateMissionInput(list.get(2), level);
        String mission = list.get(2);

        return new Pair(course, level, mission);
    }

    public List<String> shuffleNames(Pair pair) {
        Course course = pair.getCourse();
        Crews crews = CrewRepository.findByCourse(course);

        List<String> crewNames = crews.getCrewNames();
        return nameShuffler.shuffle(crewNames);
    }


    public void pairMatch(Pair pair, List<String> shuffledNames) {
        // 이미 페어가 정보는 없다고 판단됐기 때문에
        // 같은 레벨에 같은 크루가 매칭 되어 있는지만 판단하면 된다.
        List<List<PairCrew>> crews = PairGroupRepository.findAllByLevel(pair.getLevel());

        // shuffledNames 에서 2명씩 추출해야 됨
        // 7이면 7번 반복 1,2 / 3,4
        // 1,2 / 3,4 / 5,6,7
        List<PairCrew> newPairCrew = new ArrayList<>();
        int size = shuffledNames.size(); // 7
        for (int i = 0; i < (size / 2); ++i) { // 0,1 / 2,3 / 4,5 / 6
            List<String> crewNames = new ArrayList<>();
            crewNames.add(shuffledNames.get(2*i));
            crewNames.add(shuffledNames.get(2*i + 1));
            if (i == (size / 2) - 1 && size % 2 != 0) {
                crewNames.add(shuffledNames.get(2 * i + 2));
            }
            for (List<PairCrew> crew : crews) {
                for (PairCrew pairCrew : crew) {
                    if (pairCrew.isAlreadyMatch(crewNames)) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            newPairCrew.add(new PairCrew(crewNames));
        }

        PairGroupRepository.addPairGroup(pair, newPairCrew);
    }

    public List<PairCrew> findMatchingCrewByPair(Pair pair) {
        return PairGroupRepository.findByPair(pair);
    }

    public void resetPairMatching() {
        PairGroupRepository.reset();
    }
}
