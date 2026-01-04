package pairmatching.domain;

import java.util.Arrays;

public enum Course {
    BACKEND("백엔드"),
    FRONTEND("프론트엔드");

    private String name;

    Course(String name) {
        this.name = name;
    }

    // 추가 기능 구현
    public static boolean contains(String name) {
        return Arrays.stream(Course.values())
                .anyMatch(course -> course.name.equals(name));
    }

    public static Course of(String input) {
        if (input.equals(BACKEND.name)) {
            return BACKEND;
        }
        return FRONTEND;
    }

    public String getName() {
        return name;
    }

    public boolean isSame(Course course) {
        return this.name.equals(course.getName());
    }

}
