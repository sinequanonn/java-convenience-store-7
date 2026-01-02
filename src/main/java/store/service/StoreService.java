package store.service;

import store.domain.Promotion;
import store.domain.Promotions;
import store.io.FileReader;
import store.utils.Validator;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StoreService {

    public Promotions initiatePromotion(List<String> promotions) {
        Map<String, Promotion> promotionMap = new HashMap<>();
        for (String promotionStr : promotions) {
            Promotion promotion = extractedPromotionInfo(promotionStr);
            promotionMap.put(promotion.getName(), promotion);
        }
        return new Promotions(promotionMap);
    }

    private Promotion extractedPromotionInfo(String promotionStr) {
        String[] promotionInfo = promotionStr.split(",");
        Validator.validatePromotion(promotionInfo);
        String promotionName = promotionInfo[0];
        String buy = promotionInfo[1];
        String get = promotionInfo[2];
        LocalDate startDate = LocalDate.parse(promotionInfo[3]);
        LocalDate endDate = LocalDate.parse(promotionInfo[4]);
        return new Promotion(promotionName, buy, get, startDate, endDate);
    }
}
