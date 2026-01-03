package pairmatching.domain;

public enum Mission {
    RACINGCAR("자동차경주"),
    LOTTO("로또"),
    BASEBALL("숫자야구게임"),
    SHOPPINGCART("장바구니"),
    PAYMENT("결제"),
    SUBWAYMAP("지하철노선도"),
    IMPROVEMENT("성능개선"),
    CICD("배포");

    private final String name;

    Mission(final String name) {
        this.name = name;
    }
}
