package pairmatching.domain;

import java.util.Arrays;

public enum Answer {
    YES("네"),
    NO("아니오"),
    ;

    private final String answer;

    Answer(final String answer) {
        this.answer = answer;
    }

    public static Answer of(String input) {
        if (input.equals(YES.answer)) {
            return YES;
        }
        return NO;
    }

    public static boolean contains(String input) {
        return Arrays.stream(Answer.values())
                .anyMatch(answer -> answer.answer.equals(input));
    }
}
