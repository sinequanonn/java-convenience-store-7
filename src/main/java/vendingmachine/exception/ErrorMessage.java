package vendingmachine.exception;

public enum ErrorMessage {
    INVALID("유효하지 않습니다."),;

    private static final String ERROR_PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX + message;
    }
}
