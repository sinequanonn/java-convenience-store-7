package subway.exception;

public enum ErrorMessage {
    INVALID("유효하지 않은 입력입니다."),
    INVALID_MENU_SELECTION("선택할 수 없는 기능입니다."),
    INVALID_STATION_NAME_LENGTH("역 이름은 2글자 이상이어야 합니다."),
    INVALID_LINE_NAME_LENGTH("노선 이름은 2글자 이상이어야 합니다."),
    DUPLICATED_STATION_NAME("이미 등록된 역 이름입니다."),
    NOT_FOUND_STATION("존재하지 않는 역입니다."),
    ALREADY_EXIST_IN_LINE("이미 노선에 존재하는 역입니다."),
    NOT_FOUND_LINE("존재하지 않는 노선입니다."),
    INVALID_ORDER_RANGE("유효하지 않은 순서 번호입니다."),
    REGISTERED_IN_LINE("노선에 역이 등록되어 있어 삭제할 수 없습니다"),
    INVALID_DELETE_CONDITION("노선에 역이 2개인 경우는 삭제할 수 없습니다.");

    private static final String ERROR_PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(final String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX + message;
    }
}
