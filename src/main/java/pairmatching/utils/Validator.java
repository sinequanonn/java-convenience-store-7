package pairmatching.utils;

import pairmatching.domain.Course;
import pairmatching.domain.Level;
import pairmatching.domain.MissionRepository;
import pairmatching.exception.ErrorMessage;

import java.util.List;

public class Validator {
    public static void validateInputSize(List<String> list) {
        if (list.size() != 3) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
        }
    }

    public static void validateCourseName(String input) {
        if (!Course.contains(input)) {
            throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_COURSE.getMessage());
        }
    }

    public static void validateLevelName(String input) {
        if (!Level.contains(input)) {
            throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_LEVEL.getMessage());
        }
    }

    public static void validateMissionInput(String input, Level level) {
        if (!MissionRepository.containsMission(level, input)) {
            throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_MISSION.getMessage());
        }
    }
}
