package store.service;

import store.domain.Coin;
import store.domain.RandomNumberGenerator;
import store.domain.VendingMachine;

import java.util.HashMap;
import java.util.Map;

public class VMService {
    private final RandomNumberGenerator generator;

    public VMService(RandomNumberGenerator generator) {
        this.generator = generator;
    }

    public VendingMachine createVM(int targetMoney) {
        // 여기서 무작위로 동전 생성하기 하면 될 듯?
        int money = 0;
        Map<Coin, Integer> coins = new HashMap<>();
        while (money != targetMoney) {
            int newMoney = generator.generate();
            if (money + newMoney > targetMoney) {
                continue;
            }
            Coin coin = Coin.of(newMoney);
            coins.put(coin, coins.getOrDefault(coin, 0) + 1);
            money += newMoney;
        }
        return new VendingMachine(coins);
    }
}
