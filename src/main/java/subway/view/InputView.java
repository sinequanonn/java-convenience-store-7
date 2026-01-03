package subway.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.stream.DoubleStream;

public class InputView {
    private static final String SELECTION_MESSAGE = "## 원하는 기능을 선택하세요.";
    private static final String INPUT_STATION_NAME_MESSAGE = "## 등록할 역 이름을 입력하세요.";
    private static final String INPUT_LINE_NAME_MESSAGE = "## 등록할 노선 이름을 입력하세요.";
    private static final String INPUT_LINE_NAME = "## 노선을 입력하세요.";
    private static final String INPUT_STATION_NAME = "## 역이름을 입력하세요.";
    private static final String INPUT_ORDER_MESSAGE = "## 순서를 입력하세요.";
    private static final String INPUT_LINE_FIRST_STATION_MESSAGE = "## 등록할 노선의 상행 종점역 이름을 입력하세요.";
    private static final String INPUT_LINE_LAST_STATION_MESSAGE = "## 등록할 노선의 하행 종점역 이름을 입력하세요.";
    private static final String INPUT_DELETE_LINE_MESSAGE = "## 삭제할 노선 이름을 입력하세요.";
    private static final String INPUT_DELETE_STATION_MESSAGE = "## 삭제할 역 이름을 입력하세요.";
    private static final String INPUT_DELETE_SECTION_STATION_MESSAGE = "## 삭제할 구간의 역을 입력하세요.";
    private static final String INPUT_DELETE_SECTION_LINE_MESSAGE = "## 삭제할 구간의 노선을 입력하세요.";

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

    public String inputLineNameForRegisterSection() {
        System.out.println(INPUT_LINE_NAME);
        return Console.readLine();
    }

    public String inputStationNameForRegisterSection() {
        System.out.println(INPUT_STATION_NAME);
        return Console.readLine();
    }

    public String inputOrderForRegisterSection() {
        System.out.println(INPUT_ORDER_MESSAGE);
        return Console.readLine();
    }

    public String inputDeleteLineName() {
        System.out.println(INPUT_DELETE_LINE_MESSAGE);
        return Console.readLine();
    }

    public String inputDeleteStation() {
        System.out.println(INPUT_DELETE_STATION_MESSAGE);
        return Console.readLine();
    }

    public String inputDeleteSectionStationName() {
        System.out.println(INPUT_DELETE_SECTION_STATION_MESSAGE);
        return Console.readLine();
    }

    public String inputDeleteSectionLineName() {
        System.out.println(INPUT_DELETE_SECTION_LINE_MESSAGE);
        return Console.readLine();
    }
}
