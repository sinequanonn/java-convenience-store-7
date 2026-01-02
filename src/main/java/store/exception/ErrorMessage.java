package store.exception;

public enum ErrorMessage {
    INVALID("유효하지 않은 입력입니다."),
    INVALID_PROMOTION_INFO("프로모션 정보가 유효하지 않습니다"),
    INVALID_LOCAL_DATE_FORMAT("날짜 형식이 올바르지 않습니다."),
    INVALID_PRODUCT_INFO("상품 정보가 유효하지 않습니다.");

    private static final String ERROR_PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(final String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX + message;
    }
}
