package subway.domain;

import subway.exception.ErrorMessage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class LineRepository {
    private static final List<Line> lines = new ArrayList<>();

    public static List<Line> lines() {
        return Collections.unmodifiableList(lines);
    }

    public static void addLine(Line line) {
        lines.add(line);
    }

    public static boolean deleteLineByName(String name) {
        return lines.removeIf(line -> Objects.equals(line.getName(), name));
    }

    public static boolean isContain(String input) {
        return lines.stream()
                .anyMatch(line -> line.isSame(input));
    }

    public static Line findByName(String lineName) {
        return lines.stream()
                .filter(line -> line.isSame(lineName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessage.NOT_FOUND_LINE.getMessage()));
    }

    public static List<Line> findAll() {
        return lines;
    }
}
