package store.service;

import store.domain.*;
import store.utils.InputConverter;
import store.utils.Validator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        List<Product> products = new ArrayList<>();
        List<PromotionProduct> promotionProducts = new ArrayList<>();
        for (String line : lines) {
            extractProductInfo(line, products, promotionProducts);
        }
        return new Store(products, promotionProducts);
    }

    private static void extractProductInfo(String line, List<Product> products, List<PromotionProduct> promotionProducts) {
        String[] productInfo = line.split(",");
        Validator.validateProduct(productInfo);
        String name = productInfo[0];
        int price = InputConverter.convertStringToInt(productInfo[1]);
        int quantity = InputConverter.convertStringToInt(productInfo[2]);
        String promotionName = productInfo[3];
        if (promotionName.equals("null")) {
            products.add(new Product(name, price, quantity));
            return;
        }
        promotionProducts.add(new PromotionProduct(name, price, quantity, promotionName));
    }

    private Promotion extractedPromotionInfo(String line) {
        String[] promotionInfo = line.split(",");
        Validator.validatePromotion(promotionInfo);
        String promotionName = promotionInfo[0];
        String buy = promotionInfo[1];
        String get = promotionInfo[2];
        LocalDate startDate = InputConverter.convertStringToLocalDate(promotionInfo[3]);
        LocalDate endDate = InputConverter.convertStringToLocalDate(promotionInfo[4]);
        return new Promotion(promotionName, buy, get, startDate, endDate);
    }
}
