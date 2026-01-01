package store.exception;

public enum ErrorMessage {
    INVALID("유효하지 않습니다.");

    private final String message;

    ErrorMessage(final String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
