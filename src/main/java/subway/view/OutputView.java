package subway.view;

import subway.domain.menu.MainMenu;

public class OutputView {
    private static final String MAIN_MENU_MESSAGE = "## 메인 화면";
    private static final String MENU_FORMAT = "%s. %s\n";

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
        printEmptyLine();
    }

    private void printEmptyLine() {
        System.out.println();
    }
}
