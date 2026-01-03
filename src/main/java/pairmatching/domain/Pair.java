package pairmatching.domain;

public class Pair {
    private final Course course;
    private final Level level;
    private final String mission;

    public Pair(Course course, Level level, String mission) {
        this.course = course;
        this.level = level;
        this.mission = mission;
    }
}
