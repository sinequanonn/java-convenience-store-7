package store.domain;

import java.util.Map;

public class Promotions {
    private Map<String, Promotion> promotions;

    public Promotions(Map<String, Promotion> promotions) {
        this.promotions = promotions;
    }

    public Map<String, Promotion> getPromotions() {
        return promotions;
    }

    public boolean existPromotion(String name) {
        return promotions.containsKey(name);
    }

    public boolean isValid(String name) {
        Promotion promotion = promotions.get(name);
        return promotion.isValid();
    }

    public boolean isApplied(String name, int quantity) {
        Promotion promotion = promotions.get(name);
        return promotion.isApplied(quantity);
    }
}
