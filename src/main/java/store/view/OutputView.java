package store.view;

import store.domain.Coin;
import store.domain.VendingMachine;

import java.util.Map;

public class OutputView {
    private static final String COIN_STATUS_MESSAGE = "자판기가 보유한 동전";
    private static final String COIN_STATUS_FORMAT = "%d원 - %d개\n";

    public void printError(String message) {
        System.out.println(message);
    }

    public void printVMCoinStatus(Map<Coin, Integer> coins) {
        System.out.println(COIN_STATUS_MESSAGE);
        printCoinStatus(coins, Coin.COIN_500);
        printCoinStatus(coins, Coin.COIN_100);
        printCoinStatus(coins, Coin.COIN_50);
        printCoinStatus(coins, Coin.COIN_10);
    }

    private void printCoinStatus(Map<Coin, Integer> coins, Coin coin) {
        System.out.printf(COIN_STATUS_FORMAT, coin.getAmount(), coins.getOrDefault(coin, 0));
    }
}
