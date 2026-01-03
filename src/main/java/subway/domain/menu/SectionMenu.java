package subway.domain.menu;

public enum SectionMenu {
    FIRST("1", "구간 등록"),
    SECOND("2", "구간 삭제"),
    BACK("B", "돌아가기"),;

    private final String order;
    private final String message;

    SectionMenu(final String order, final String message) {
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
