package store.service;

import store.domain.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VMService {
    private final RandomNumberGenerator generator;

    public VMService(RandomNumberGenerator generator) {
        this.generator = generator;
    }

    public VendingMachine createVM(int targetMoney) {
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

    public void buyItem(Items items, String itemName, Money userMoney) {
        Item item = items.findByName(itemName);
        int itemPrice = item.getPrice();
        if (userMoney.canBuy(itemPrice)) {
            userMoney.spendMoney(itemPrice);
            item.isSold();
        }
    }

    public boolean canBuyWithUserMoney(Items items, Money userMoney) {
        return userMoney.getMoney() > items.findItemMinPrice();
    }

    public boolean checkItemSoldOut(Items items) {
        Map<String, Item> itemList = items.getItems();
        int soldCount = 0;
        for (Item item : itemList.values()) {
            if (!item.isNotSoldOut()) {
                soldCount += 1;
            }
        }
        return itemList.size() == soldCount;
    }

    public Map<Coin, Integer> calculateReturnCoin(VendingMachine vm, int money, Money userMoney) {
        if (money <= userMoney.getMoney()) {
            return vm.getCoins();
        }
        return vm.calculateMinReturn(userMoney.getMoney());
    }
}
