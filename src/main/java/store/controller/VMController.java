package store.controller;

import store.domain.*;
import store.exception.ErrorMessage;
import store.service.VMService;
import store.utils.InputConverter;
import store.utils.InputValidator;
import store.view.InputView;
import store.view.OutputView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class VMController {
    private final InputView inputView;
    private final OutputView outputView;
    private final VMService vmService;

    public VMController(InputView inputView, OutputView outputView, VMService vmService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.vmService = vmService;
    }

    public void run() {
        int money = inputVMMoney();
        VendingMachine vm = vmService.createVM(money);
        outputView.printVMCoinStatus(vm.getCoins());

        Items items = inputItems(); // 상품들
        Money userMoney = inputUserMoney();

        while (vmService.checkItemSoldOut(items) || vmService.canBuyWithUserMoney(items, userMoney)) {
            outputView.printUserMoneyStatus(userMoney.getMoney());
            String itemName = inputBuyingItem(items);
            vmService.buyItem(items, itemName, userMoney);
        }
//        outputView.printUserMoneyStatus(userMoney.getMoney());
        Map<Coin, Integer> returnCoins = vmService.calculateReturnCoin(vm, money, userMoney);

        outputView.printReturnCoins(returnCoins);
    }

    private <T> T execute(Supplier<T> inputSupplier) {
        while (true) {
            try {
                return inputSupplier.get();
            } catch (IllegalArgumentException exception) {
                outputView.printError(exception.getMessage());
            }
        }
    }

    private int inputVMMoney() {
        return execute(() -> {
            int money = InputConverter.convertStrToInt(inputView.inputVMMoney());
            InputValidator.validateVMInputMoney(money);

            return money;
        });
    }

    private Items inputItems() {
        return execute(() -> {
            Map<String, Item> items = new HashMap<>();
            String input = inputView.inputItems();
            List<String> list = InputConverter.convertStrToList(input);
            for (String s : list) {
                String[] split = s.split(",");
                if (split.length != 3) {
                    throw new IllegalArgumentException("유효하지 않은 상품 입력입니다.");
                }
                String itemName = split[0];
                String moneyStr = split[1];
                int itemMoney = InputConverter.convertStrToInt(moneyStr);
                InputValidator.validateItemMoney(itemMoney);
                String amountStr = split[2];
                int itemAmount = InputConverter.convertStrToInt(amountStr);
                InputValidator.validateItemAmount(itemAmount);
                Item item = new Item(itemName, itemMoney, itemAmount);
                items.put(itemName, item);
            }
            return new Items(items);
        });
    }

    private Money inputUserMoney() {
        return execute(() -> {
            int userMoney = InputConverter.convertStrToInt(inputView.inputUserMoney());
            InputValidator.validateUserMoney(userMoney);
            return new Money(userMoney);
        });
    }

    private String inputBuyingItem(Items items) {
        return execute(() -> {
            String itemName = inputView.inputBuyingItem();
            validateExistItem(items, itemName);
            return itemName;
        });
    }

    private void validateExistItem(Items items, String itemName) {
        if (!items.existItem(itemName)) {
            throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_ITEM.getMessage());
        }
    }
}
