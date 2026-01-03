package subway.domain.menu;

public enum MainMenu {
    FIRST("1", "역 관리"),
    SECOND("2", "노선 관리"),
    THIRD("3", "구간 관리"),
    FOURTH("4", "지하철 노선도 출력"),
    QUIT("Q", "종료"),;

    private final String order;
    private final String message;

    MainMenu(final String order, final String message) {
        this.order = order;
        this.message = message;
    }

    public String getOrder() {
        return order;
    }

    public String getMessage() {
        return message;
    }

    public static boolean contains(String menu) {
        if (menu.equals(FIRST.order)) {
            return true;
        }
        if (menu.equals(SECOND.order)) {
            return true;
        }
        if (menu.equals(THIRD.order)) {
            return true;
        }
        if (menu.equals(FOURTH.order)) {
            return true;
        }
        if (menu.equals(QUIT.order)) {
            return true;
        }

        return false;
    }
}
