package store.domain;

import java.util.*;

public class Store {
    private HashMap<String, Product> products;
    private HashMap<String, PromotionProduct> promotionProducts;

    public Store(HashMap<String, Product> products, HashMap<String, PromotionProduct> promotionProducts) {
        this.products = products;
        this.promotionProducts = promotionProducts;
    }

    public boolean existProduct(String name) {
        return products.containsKey(name) || promotionProducts.containsKey(name);
    }

    public boolean canBuyProduct(String name, int quantity) {
        int stockCount = products.get(name).getQuantity() + promotionProducts.get(name).getQuantity();
        return stockCount >= quantity;
    }

    public Set<String> getProductNames() {
        return products.keySet();
    }

    public Map<String, Product> getProducts() {
        return products;
    }

    public Map<String, PromotionProduct> getPromotionProducts() {
        return promotionProducts;
    }


}
