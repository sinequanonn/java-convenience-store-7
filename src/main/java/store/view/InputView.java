package store.view;

import camp.nextstep.edu.missionutils.Console;
import org.w3c.dom.ls.LSOutput;

public class InputView {
    private static final String INPUT_PRODUCT_MESSAGE = "구매하실 상품명과 수량을 입력해 주세요. (예: [사이다-2],[감자칩-1])";

    public String input() {
        return Console.readLine();
    }

    public String inputPurchaseProducts() {
        System.out.println(INPUT_PRODUCT_MESSAGE);
        return Console.readLine();
    }
}
