package store.domain;

import java.util.HashMap;
import java.util.Map;

public class VendingMachine {
    private final Map<Coin, Integer> coins;

    public VendingMachine(Map<Coin, Integer> coins) {
        this.coins = coins;
    }

    public Map<Coin, Integer> getCoins() {
        return coins;
    }

    public Map<Coin, Integer> calculateMinReturn(int money) {
        Map<Coin, Integer> returnCoins = new HashMap<>();
        for (Coin coin : coins.keySet()) {
            int amount = coin.getAmount();
            int needCount = money / amount;

            if (needCount > coins.getOrDefault(coin, 0)) {
                needCount = coins.getOrDefault(coin, 0);
            }
            returnCoins.put(coin, needCount);
            money = money - (coin.getAmount() * needCount);
        }
        return returnCoins;
    }
}
