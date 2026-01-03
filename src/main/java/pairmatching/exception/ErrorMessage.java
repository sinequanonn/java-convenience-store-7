package pairmatching.exception;

public enum ErrorMessage {
    INVALID("유효하지 않습니다."),
    INVALID_MAIN_MENU("유효하지 않은 기능 선택입니다."),
    INVALID_INPUT("유효하지 않은 입력입니다."),
    NOT_FOUND_COURSE("존재하지 않는 과정명입니다."),
    NOT_FOUND_LEVEL("존재하지 않는 레벨명입니다."),
    NOT_FOUND_MISSION("존재하지 않는 미션명입니다."),;

    private static final String ERROR_PREFIX = "[ERROR] ";
    private String message;

    ErrorMessage(final String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX + message;
    }
}
