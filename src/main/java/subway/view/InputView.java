package subway.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String SELECTION_MESSAGE = "## 원하는 기능을 선택하세요.";

    public String inputMenuSelection() {
        printEmptyLine();
        System.out.println(SELECTION_MESSAGE);
        return Console.readLine();
    }

    private void printEmptyLine() {
        System.out.println();
    }

    public String input() {
        return Console.readLine();
    }
}
