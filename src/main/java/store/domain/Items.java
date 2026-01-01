package store.domain;

import java.util.*;

public class Items {
    private final Map<String, Item> items;

    public Items(Map<String, Item> items) {
        this.items = items;
    }

    public Map<String, Item> getItems() {
        return items;
    }

    public boolean existItem(String name) {
        return items.containsKey(name);
    }

    public Item findByName(String itemName) {
        return items.get(itemName);
    }

    public int findItemMinPrice() {
        Collection<Item> itemList = items.values();
        return itemList.stream()
                .peek(Item::isNotSoldOut)
                .mapToInt(Item::getPrice)
                .min()
                .orElse(0);
    }
}
