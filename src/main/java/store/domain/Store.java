package store.domain;

import java.util.List;

public class Store {
    private List<Product> products;
    private List<PromotionProduct> promotionProducts;

    public Store(List<Product> items, List<PromotionProduct> promotionItems) {
        this.products = items;
        this.promotionProducts = promotionItems;
    }

    public List<Product> getProducts() {
        return products;
    }

    public List<PromotionProduct> getPromotionProducts() {
        return promotionProducts;
    }
}
