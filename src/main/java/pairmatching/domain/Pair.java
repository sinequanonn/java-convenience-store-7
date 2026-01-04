package pairmatching.domain;

import java.util.Objects;

public class Pair {
    private final Course course;
    private final Level level;
    private final String mission;

    public Pair(Course course, Level level, String mission) {
        this.course = course;
        this.level = level;
        this.mission = mission;
    }

    public Course getCourse() {
        return course;
    }

    public Level getLevel() {
        return level;
    }

    public boolean isSameLevel(Level level) {
        return level.getName().equals(this.level.getName());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pair pair = (Pair) o;
        return Objects.equals(course, pair.course) && Objects.equals(level, pair.level) && Objects.equals(mission, pair.mission);
    }
}
