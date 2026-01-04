package pairmatching.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String MAIN_MENU_MESSAGE = "기능을 선택하세요.\n" +
            "1. 페어 매칭\n" +
            "2. 페어 조회\n" +
            "3. 페어 초기화\n" +
            "Q. 종료";
    private static final String INPUT_PAIR_MATCH_INFO_MESSAGE = "과정, 레벨, 미션을 선택하세요.\nex) 백엔드, 레벨1, 자동차경주";
    private static final String INPUT_RE_MATCH_PAIR_MESSAGE = "매칭 정보가 있습니다. 다시 매칭하시겠습니까?\n네 | 아니오";

    public String input() {
        return Console.readLine();
    }

    public String inputMainSelection() {
        System.out.println(MAIN_MENU_MESSAGE);
        return Console.readLine();
    }

    public String inputPairMatchingInfo() {
        System.out.println(INPUT_PAIR_MATCH_INFO_MESSAGE);
        return Console.readLine();
    }

    public String inputReMatchPair() {
        printEmptyLine();
        System.out.println(INPUT_RE_MATCH_PAIR_MESSAGE);
        return Console.readLine();
    }

    private void printEmptyLine() {
        System.out.println();
    }
}
