package store.domain;

public class Money {
    private int money;

    public Money(int money) {
        this.money = money;
    }

    public int getMoney() {
        return money;
    }

    public boolean canBuy(int money) {
        return this.money >= money;
    }

    public void spendMoney(int money) {
        this.money -= money;
    }
}
