package pairmatching.domain;

import java.util.Arrays;

public enum MainMenu {
    FIRST("1"),
    SECOND("2"),
    THIRD("3"),
    QUIT("Q");

    private final String menu;

    MainMenu(final String menu) {
        this.menu = menu;
    }

    public static MainMenu of(String input) {
        if (input.equals(FIRST.menu)) {
            return FIRST;
        }
        if (input.equals(SECOND.menu)) {
            return SECOND;
        }
        if (input.equals(THIRD.menu)) {
            return THIRD;
        }
        return QUIT;
    }

    public static boolean contains(String name) {
        return Arrays.stream(MainMenu.values())
                .anyMatch(mainmenu -> mainmenu.menu.equals(name));
    }
}
