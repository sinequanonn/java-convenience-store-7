package store.service;

import store.domain.*;
import store.utils.InputConverter;
import store.utils.Validator;

import java.time.LocalDate;
import java.util.*;

public class StoreService {

    public Promotions initiatePromotion(List<String> lines) {
        Map<String, Promotion> promotionMap = new HashMap<>();
        for (String line : lines) {
            Promotion promotion = extractedPromotionInfo(line);
            promotionMap.put(promotion.getName(), promotion);
        }
        return new Promotions(promotionMap);
    }

    public Store initiateStore(List<String> lines) {
        HashMap<String, Product> products = new LinkedHashMap<>();
        HashMap<String, PromotionProduct> promotionProducts = new LinkedHashMap<>();
        for (String line : lines) {
            extractProductInfo(line, products, promotionProducts);
        }
        return new Store(products, promotionProducts);
    }

    public boolean isPromotionAvailable(Promotions promotions, Store store, String productName) {
        if (!store.existPromotionProduct(productName)) {
            return false;
        }
        PromotionProduct promotionProduct = store.findPromotionProductByName(productName);
        return promotions.isValid(promotionProduct.getPromotionName());
    }

    private static void extractProductInfo(String line, Map<String, Product> products, Map<String, PromotionProduct> promotionProducts) {
        String[] productInfo = line.split(",");
        Validator.validateProduct(productInfo);
        String name = productInfo[0];
        int price = InputConverter.convertStringToInt(productInfo[1]);
        int quantity = InputConverter.convertStringToInt(productInfo[2]);
        String promotionName = productInfo[3];
        if (promotionName.equals("null")) {
            products.put(name, new Product(name, price, quantity));
            return;
        }
        promotionProducts.put(name, new PromotionProduct(name, price, quantity, promotionName));
    }

    private Promotion extractedPromotionInfo(String line) {
        String[] promotionInfo = line.split(",");
        Validator.validatePromotion(promotionInfo);
        String promotionName = promotionInfo[0];
        int buy = InputConverter.convertStringToInt(promotionInfo[1]);
        int get = InputConverter.convertStringToInt(promotionInfo[2]);
        LocalDate startDate = InputConverter.convertStringToLocalDate(promotionInfo[3]);
        LocalDate endDate = InputConverter.convertStringToLocalDate(promotionInfo[4]);
        return new Promotion(promotionName, buy, get, startDate, endDate);
    }
}
