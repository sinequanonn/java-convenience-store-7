package subway.view;

import subway.domain.menu.LineMenu;
import subway.domain.menu.MainMenu;
import subway.domain.menu.SectionMenu;
import subway.domain.menu.StationMenu;

import java.util.List;

public class OutputView {
    private static final String INFO_PREFIX = "[INFO] ";

    private static final String MAIN_MENU_MESSAGE = "## 메인 화면";
    private static final String STATION_MENU_MESSAGE = "## 역 관리 화면";
    private static final String LINE_MENU_MESSAGE = "## 노선 관리 화면";
    private static final String SECTION_MENU_MESSAGE = "## 구간 관리 화면";
    private static final String MENU_FORMAT = "%s. %s\n";
    private static final String STATION_CREATE_MESSAGE = "지하철 역이 등록되었습니다.";
    private static final String LINE_CREATE_MESSAGE = "지하철 노선이 등록되었습니다.";
    private static final String SECTION_REGISTER_MESSAGE = "구간이 등록되었습니다.";
    private static final String SUBWAY_MAP_MESSAGE = "## 지하철 노선도";
    private static final String STATION_STATUS_MESSAGE = "## 역 목록";
    private static final String HYPHEN = "---";
    private static final String STATION_DELETE_MESSAGE = "지하철 역이 삭제되었습니다.";
    private static final String LINE_DELETE_MESSAGE = "지하철 노선이 삭제되었습니다.";
    private static final String SECTION_DELETE_MESSAGE = "구간이 삭제되었습니다.";

    public void printError(String message) {
        System.out.println(message);
    }

    public void printMainMenu() {
        System.out.println(MAIN_MENU_MESSAGE);
        System.out.printf(MENU_FORMAT, MainMenu.FIRST.getOrder(), MainMenu.FIRST.getMessage());
        System.out.printf(MENU_FORMAT, MainMenu.SECOND.getOrder(), MainMenu.SECOND.getMessage());
        System.out.printf(MENU_FORMAT, MainMenu.THIRD.getOrder(), MainMenu.THIRD.getMessage());
        System.out.printf(MENU_FORMAT, MainMenu.FOURTH.getOrder(), MainMenu.FOURTH.getMessage());
        System.out.printf(MENU_FORMAT, MainMenu.QUIT.getOrder(), MainMenu.QUIT.getMessage());
    }

    public void printStationMenu() {
        printEmptyLine();
        System.out.println(STATION_MENU_MESSAGE);
        System.out.printf(MENU_FORMAT, StationMenu.FIRST.getOrder(), StationMenu.FIRST.getMessage());
        System.out.printf(MENU_FORMAT, StationMenu.SECOND.getOrder(), StationMenu.SECOND.getMessage());
        System.out.printf(MENU_FORMAT, StationMenu.THIRD.getOrder(), StationMenu.THIRD.getMessage());
        System.out.printf(MENU_FORMAT, StationMenu.BACK.getOrder(), StationMenu.BACK.getMessage());
    }

    public void printLineMenu() {
        printEmptyLine();
        System.out.println(LINE_MENU_MESSAGE);
        System.out.printf(MENU_FORMAT, LineMenu.FIRST.getOrder(), LineMenu.FIRST.getMessage());
        System.out.printf(MENU_FORMAT, LineMenu.SECOND.getOrder(), LineMenu.SECOND.getMessage());
        System.out.printf(MENU_FORMAT, LineMenu.THIRD.getOrder(), LineMenu.THIRD.getMessage());
        System.out.printf(MENU_FORMAT, LineMenu.BACK.getOrder(), LineMenu.BACK.getMessage());
    }

    public void printSectionMenu() {
        printEmptyLine();
        System.out.println(SECTION_MENU_MESSAGE);
        System.out.printf(MENU_FORMAT, SectionMenu.FIRST.getOrder(), SectionMenu.FIRST.getMessage());
        System.out.printf(MENU_FORMAT, SectionMenu.SECOND.getOrder(), SectionMenu.SECOND.getMessage());
        System.out.printf(MENU_FORMAT, SectionMenu.BACK.getOrder(), SectionMenu.BACK.getMessage());
    }

    public void printSuccessCreateStationMessage() {
        printEmptyLine();
        System.out.println(INFO_PREFIX + STATION_CREATE_MESSAGE);
    }

    private void printEmptyLine() {
        System.out.println();
    }

    public void printSuccessCreateLineMessage() {
        printEmptyLine();
        System.out.println(INFO_PREFIX + LINE_CREATE_MESSAGE);
    }

    public void printSuccessRegisterSection() {
        printEmptyLine();
        System.out.println(INFO_PREFIX + SECTION_REGISTER_MESSAGE);
    }

    public void printSubwayMapMessage() {
        System.out.println(SUBWAY_MAP_MESSAGE);
    }

    public void printLineStatus(List<String> names) {
        for (String name : names) {
            System.out.println(INFO_PREFIX + name);
        }
        printEmptyLine();
    }

    public void printLineName(String name) {
        System.out.println(INFO_PREFIX + name);
        System.out.println(INFO_PREFIX + HYPHEN);
    }

    public void printLineSections(List<String> names) {
        for (String name : names) {
            System.out.println(INFO_PREFIX + name);
        }
        printEmptyLine();
    }

    public void printStationStatus(List<String> stationNames) {
        System.out.println(STATION_STATUS_MESSAGE);
        for (String stationName : stationNames) {
            System.out.println(INFO_PREFIX + stationName);
        }
    }

    public void printSuccessDeleteStationMessage() {
        printEmptyLine();
        System.out.println(INFO_PREFIX + STATION_DELETE_MESSAGE);
        printEmptyLine();
    }

    public void printSuccessDeleteLineMessage() {
        printEmptyLine();
        System.out.println(INFO_PREFIX + LINE_DELETE_MESSAGE);
        printEmptyLine();

    }

    public void printSuccessDeleteSectionMessage() {
        printEmptyLine();
        System.out.println(INFO_PREFIX + SECTION_DELETE_MESSAGE);
        printEmptyLine();
    }
}
