package com.university.florist.factory;

import com.university.florist.model.Flower;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class FlowerFactory {
    protected static final Logger logger = LogManager.getLogger(FlowerFactory.class);

    protected static final double DEFAULT_PRICE = 10.0;
    protected static final int DEFAULT_FRESHNESS = 5;
    protected static final double DEFAULT_STEM_LENGTH = 40.0;

    public abstract Flower createFlower(String name, double price, int freshness, double stemLength, String extraParam);

    protected String sanitizeName(String name) {
        if (name == null || name.isBlank()) {
            logger.warn("Invalid flower name provided. Applying default 'Unnamed Flower'.");
            return "Unnamed Flower";
        }
        return name.trim();
    }

    protected double sanitizePrice(double price) {
        if (price <= 0) {
            logger.warn("Invalid price ({}). Applying default price: {}", price, DEFAULT_PRICE);
            return DEFAULT_PRICE;
        }
        return price;
    }

    protected int sanitizeFreshness(int freshness) {
        if (freshness < 1 || freshness > 10) {
            logger.warn("Invalid freshness level ({}). Must be 1..10. Applying default: {}", freshness, DEFAULT_FRESHNESS);
            return DEFAULT_FRESHNESS;
        }
        return freshness;
    }

    protected double sanitizeStemLength(double stemLength) {
        if (stemLength <= 0 || stemLength > 200) {
            logger.warn("Invalid stem length ({}). Applying default: {}", stemLength, DEFAULT_STEM_LENGTH);
            return DEFAULT_STEM_LENGTH;
        }
        return stemLength;
    }
}
