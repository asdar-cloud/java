package com.university.florist.factory;

import com.university.florist.model.Flower;
import com.university.florist.model.Orchid;

public class OrchidFactory extends FlowerFactory {
    private static final int DEFAULT_BRANCHES = 1;

    @Override
    public Flower createFlower(String name, double price, int freshness, double stemLength, String extraParam) {
        String validName = sanitizeName(name);
        double validPrice = sanitizePrice(price);
        int validFreshness = sanitizeFreshness(freshness);
        double validStem = sanitizeStemLength(stemLength);

        int branches;
        try {
            branches = Integer.parseInt(extraParam);
            if (branches < 1) {
                logger.warn("Orchid branch count ({}) < 1. Using default: {}", branches, DEFAULT_BRANCHES);
                branches = DEFAULT_BRANCHES;
            }
        } catch (NumberFormatException e) {
            logger.warn("Invalid branch count format '{}'. Using default: {}", extraParam, DEFAULT_BRANCHES);
            branches = DEFAULT_BRANCHES;
        }

        logger.debug("OrchidFactory created Orchid: {}", validName);
        return new Orchid(validName, validPrice, validFreshness, validStem, branches);
    }
}
