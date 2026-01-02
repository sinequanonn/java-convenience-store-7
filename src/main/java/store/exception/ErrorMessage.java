package store.exception;

public enum ErrorMessage {
    INVALID("유효하지 않은 입력입니다."),
    INVALID_PROMOTION_INFO("프로모션 정보가 유효하지 않습니다"),
    INVALID_LOCAL_DATE_FORMAT("날짜 형식이 올바르지 않습니다."),
    INVALID_PRODUCT_INFO("상품 정보가 유효하지 않습니다."),
    INVALID_PRODUCT_FORMAT("유효하지 않은 형식의 구매 상품 입력입니다."),
    NOT_FOUND_PRODUCT("존재하지 않는 상품입니다."),
    OUT_OF_STOCK("제품 수량이 부족합니다."),;

    private static final String ERROR_PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(final String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX + message;
    }
}
