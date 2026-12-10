package com.university.florist.factory;

import com.university.florist.model.Flower;
import com.university.florist.model.Rose;

public class RoseFactory extends FlowerFactory {
    @Override
    public Flower createFlower(String name, double price, int freshness, double stemLength, String extraParam) {
        String validName = sanitizeName(name);
        double validPrice = sanitizePrice(price);
        int validFreshness = sanitizeFreshness(freshness);
        double validStem = sanitizeStemLength(stemLength);
        boolean hasThorns = Boolean.parseBoolean(extraParam);

        logger.debug("RoseFactory created Rose: {}", validName);
        return new Rose(validName, validPrice, validFreshness, validStem, hasThorns);
    }
}
