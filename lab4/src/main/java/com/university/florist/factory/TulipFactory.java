package com.university.florist.factory;

import com.university.florist.model.Flower;
import com.university.florist.model.Tulip;

public class TulipFactory extends FlowerFactory {
    @Override
    public Flower createFlower(String name, double price, int freshness, double stemLength, String extraParam) {
        String validName = sanitizeName(name);
        double validPrice = sanitizePrice(price);
        int validFreshness = sanitizeFreshness(freshness);
        double validStem = sanitizeStemLength(stemLength);
        boolean isDouble = Boolean.parseBoolean(extraParam);

        logger.debug("TulipFactory created Tulip: {}", validName);
        return new Tulip(validName, validPrice, validFreshness, validStem, isDouble);
    }
}
