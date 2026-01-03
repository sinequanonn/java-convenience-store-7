package pairmatching.utils;

import pairmatching.domain.Course;

import java.util.Arrays;
import java.util.List;

public class InputConverter {
    private static final String EMPTY_SPACE = " ";
    private static final String COMMA = ",";

    public static List<String> convertStrToList(String input) {
        return Arrays.stream(input.split(EMPTY_SPACE))
                .map(String::trim)
                .toList();
    }

    public static List<String> convertStrToCourseLevelMission(String input) {
        return Arrays.stream(input.split(COMMA))
                .map(String::trim)
                .toList();
    }
}
