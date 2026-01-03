package pairmatching.exception;

public enum ErrorMessage {
    INVALID("유효하지 않습니다."),
    INVALID_MAIN_MENU("유효하지 않은 기능 선택입니다."),;

    private static final String ERROR_PREFIX = "[ERROR] ";
    private String message;

    ErrorMessage(final String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX + message;
    }
}
