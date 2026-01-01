package store.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String VM_MONEY_MESSAGE = "자판기가 보유하고 있는 금액을 입력해 주세요.";
    private static final String ITEM_INPUT_MESSAGE = "상품명과 가격, 수량을 입력해 주세요.";
    private static final String USER_MONEY_MESSAGE = "투입 금액을 입력해 주세요.";
    private static final String BUY_ITEM_MESSAGE = "구매할 상품명을 입력해 주세요.";

    public String inputVMMoney() {
        System.out.println(VM_MONEY_MESSAGE);
        return Console.readLine();
    }

    public String inputItems() {
        System.out.println(ITEM_INPUT_MESSAGE);
        return Console.readLine();
    }

    public String inputUserMoney() {
        System.out.println(USER_MONEY_MESSAGE);
        return Console.readLine();
    }

    public String inputBuyingItem() {
        System.out.println(BUY_ITEM_MESSAGE);
        return Console.readLine();
    }
}
