package subway.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String SELECTION_MESSAGE = "## 원하는 기능을 선택하세요.";
    private static final String INPUT_STATION_NAME_MESSAGE = "## 등록할 역 이름을 입력하세요.";
    private static final String INPUT_LINE_NAME_MESSAGE = "## 등록할 노선 이름을 입력하세요.";
    private static final String INPUT_LINE_FIRST_STATION_MESSAGE = "## 등록할 노선의 상행 종점역 이름을 입력하세요.";
    private static final String INPUT_LINE_LAST_STATION_MESSAGE = "## 등록할 노선의 하행 종점역 이름을 입력하세요.";


    public String inputMenuSelection() {
        printEmptyLine();
        System.out.println(SELECTION_MESSAGE);
        return Console.readLine();
    }

    public String input() {
        return Console.readLine();
    }

    public String inputStationName() {
        printEmptyLine();
        System.out.println(INPUT_STATION_NAME_MESSAGE);
        return Console.readLine();
    }

    private void printEmptyLine() {
        System.out.println();
    }

    public String inputLineName() {
        printEmptyLine();
        System.out.println(INPUT_LINE_NAME_MESSAGE);
        return Console.readLine();
    }

    public String inputLineFirstStationName() {
        printEmptyLine();
        System.out.println(INPUT_LINE_FIRST_STATION_MESSAGE);
        return Console.readLine();
    }

    public String inputLineLastStationName() {
        printEmptyLine();
        System.out.println(INPUT_LINE_LAST_STATION_MESSAGE);
        return Console.readLine();
    }
}
