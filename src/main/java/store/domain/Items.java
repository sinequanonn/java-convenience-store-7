package store.domain;

import java.util.Map;

public class Items {
    private final Map<String, Item> items;

    public Items(Map<String, Item> items) {
        this.items = items;
    }

    public Map<String, Item> getItems() {
        return items;
    }
}
