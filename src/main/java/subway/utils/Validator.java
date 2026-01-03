package subway.utils;

import subway.exception.ErrorMessage;

public class Validator {
    private static final int MIN_STATION_NAME_LENGTH = 3;
    public static void validateInputStationName(String input) {
        if (input.length() < 3) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_STATION_NAME_LENGTH.getMessage());
        }
    }

    public void validateMenuSelection() {

    }
}
