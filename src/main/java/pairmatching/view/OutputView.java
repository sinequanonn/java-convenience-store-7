package pairmatching.view;

import pairmatching.domain.Pair;
import pairmatching.domain.PairCrew;

import java.util.List;

public class OutputView {
    private static final String DIVIDER = "#############################################";
    private static final String COURSE_MISSION_MESSAGE = "과정: 백엔드 | 프론트엔드\n" +
            "미션:\n" +
            "  - 레벨1: 자동차경주 | 로또 | 숫자야구게임\n" +
            "  - 레벨2: 장바구니 | 결제 | 지하철노선도\n" +
            "  - 레벨3: \n" +
            "  - 레벨4: 성능개선 | 배포\n" +
            "  - 레벨5: ";
    private static final String PAIR_RESULT_MESSAGE = "페어 매칭 결과입니다.";
    private static final String RESET_MESSAGE = "초기화 되었습니다.";

    public void printError(String message) {
        System.out.println(message);
    }

    public void printPairMatchingInfo() {
        System.out.println(DIVIDER);
        System.out.println(COURSE_MISSION_MESSAGE);
        System.out.println(DIVIDER);
    }

    public void printPairMatchingResult(List<PairCrew> pairCrews) {
        for (PairCrew pairCrew : pairCrews) {
            System.out.println(String.join(" : ", pairCrew.getCrewNames()));
        }
        printEmptyLine();
    }

    public void printPairResultMessage() {
        printEmptyLine();
        System.out.println(PAIR_RESULT_MESSAGE);
    }

    public void printEmptyLine() {
        System.out.println();
    }

    public void printResetMessage() {
        printEmptyLine();
        System.out.println(RESET_MESSAGE);
        printEmptyLine();
    }
}
