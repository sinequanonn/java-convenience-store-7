package store.exception;

public enum ErrorMessage {
    INVALID_VM_MONEY("자판기 보유 금액은 10원 단위여야 합니다"),
    INVALID_NUMBER_FORMAT("입력은 숫자여야 합니다."),
    INVALID_ITEM_MONEY_RANGE("상품 가격은 100원 이상이어야 합니다."),
    INVALID_ITEM_MONEY("상품 가격은 10원 단위여야 합니다."),
    INVALID_AMOUNT_RANGE("상품 수량은 양수여야 합니다."),
    INVALID_USER_MONEY_RANGE("투입 금액은 양수여야 합니다."),
    INVALID_USER_MONEY("투입 금액은 10원 단위여야 합니다."),
    NOT_FOUND_ITEM("존재하지 않는 상품입니다."),;

    private static final String ERROR_PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(final String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX + message;
    }
}
