package subway.exception;

public enum ErrorMessage {
    INVALID("유효하지 않은 입력입니다."),;

    private static final String ERROR_PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(final String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX + message;
    }
}
