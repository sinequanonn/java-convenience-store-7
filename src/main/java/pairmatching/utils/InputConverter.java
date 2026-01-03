package pairmatching.utils;

import java.util.Arrays;
import java.util.List;

public class InputConverter {
    private static final String EMPTY_SPACE = " ";

    public static List<String> convertStrToList(String input) {
        return Arrays.stream(input.split(EMPTY_SPACE))
                .map(String::trim)
                .toList();
    }
}
