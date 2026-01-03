package subway.domain.menu;

public enum LineMenu {
    FIRST("1", "노선 등록"),
    SECOND("2", "노선 삭제"),
    THIRD("3", "노선 조회"),
    BACK("B", "돌아가기");

    private final String order;
    private final String message;

    LineMenu(final String order, final String message) {
        this.order = order;
        this.message = message;
    }

    public static boolean contains(String input) {
        if (input.equals(FIRST.order)) {
            return true;
        }
        if (input.equals(SECOND.order)) {
            return true;
        }
        if (input.equals(THIRD.order)) {
            return true;
        }
        if (input.equals(BACK.order)) {
            return true;
        }
        return false;
    }

    public String getOrder() {
        return order;
    }

    public String getMessage() {
        return message;
    }
}
