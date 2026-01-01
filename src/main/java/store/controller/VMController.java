package store.controller;

import store.domain.Coin;
import store.domain.VendingMachine;
import store.service.VMService;
import store.utils.InputConverter;
import store.utils.InputValidator;
import store.view.InputView;
import store.view.OutputView;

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
        Map<Coin, Integer> coins = vm.getCoins();
        for (Coin coin : coins.keySet()) {

            System.out.println(coin.getAmount() + "원 " + coins.getOrDefault(coin, 0));
        }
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
}
