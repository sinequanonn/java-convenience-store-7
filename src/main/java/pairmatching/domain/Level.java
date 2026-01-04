package pairmatching.domain;

import java.util.Arrays;

public enum Level {
    LEVEL1("레벨1"),
    LEVEL2("레벨2"),
    LEVEL3("레벨3"),
    LEVEL4("레벨4"),
    LEVEL5("레벨5"),
    ;

    private String name;

    Level(String name) {
        this.name = name;
    }

    // 추가 기능 구현
    public static boolean contains(String name) {
        return Arrays.stream(Level.values())
                .anyMatch(level -> level.name.equals(name));
    }

    public static Level of(String input) {
        if (input.equals(LEVEL1.name)) {
            return LEVEL1;
        }
        if (input.equals(LEVEL2.name)) {
            return LEVEL2;
        }
        if (input.equals(LEVEL3.name)) {
            return LEVEL3;
        }
        if (input.equals(LEVEL4.name)) {
            return LEVEL4;
        }
        return LEVEL5;
    }

    public String getName() {
        return name;
    }
}
