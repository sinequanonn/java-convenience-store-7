package store.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String VM_MONEY_MESSAGE = "자판기가 보유하고 있는 금액을 입력해 주세요.";

    public String inputVMMoney() {
        System.out.println(VM_MONEY_MESSAGE);
        return Console.readLine();
    }
}
