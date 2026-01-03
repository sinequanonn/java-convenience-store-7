package subway.utils;

import subway.exception.ErrorMessage;

public class Validator {
    private static final int MIN_STATION_NAME_LENGTH = 3;
    private static final int MIN_LINE_NAME_LENGTH = 3;
    public static void validateInputStationName(String input) {
        if (input.length() < 3) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_STATION_NAME_LENGTH.getMessage());
        }
    }

    public static void validateInputLineName(String input) {
        if (input.length() < 2) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LINE_NAME_LENGTH.getMessage());
        }
    }

    public static void validateOrderRange(int order) {
        if (order <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_ORDER_RANGE.getMessage());
        }
    }

    public static void validateLineLength(int sectionSize) {
        if (sectionSize <= 2) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_DELETE_CONDITION.getMessage());
        }
    }
}
