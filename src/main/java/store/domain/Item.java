package store.domain;

public class Item {
    private final String name;
    private final int price;
    private int amount;

    public Item(String name, int price, int amount) {
        this.name = name;
        this.price = price;
        this.amount = amount;
    }

    public void isSold() {
        if (amount > 0) {
            this.amount -= 1;
        }
    }

    public boolean isNotSoldOut() {
        return amount > 0;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getAmount() {
        return amount;
    }
}
