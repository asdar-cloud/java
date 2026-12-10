package com.university.florist.service;

import com.university.florist.comparator.FlowerFreshnessComparator;
import com.university.florist.model.Accessory;
import com.university.florist.model.Bouquet;
import com.university.florist.model.Flower;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

public class BouquetService {
    private static final Logger logger = LogManager.getLogger(BouquetService.class);

    public double calculateTotalCost(Bouquet bouquet) {
        double flowersCost = 0.0;
        for (Flower flower : bouquet.getFlowers()) {
            flowersCost += flower.getPrice();
        }

        double accessoriesCost = 0.0;
        for (Accessory accessory : bouquet.getAccessories()) {
            accessoriesCost += accessory.getPrice();
        }

        double total = flowersCost + accessoriesCost;
        logger.debug("Calculated bouquet cost: flowers={}, accessories={}, total={}",
                flowersCost, accessoriesCost, total);
        return total;
    }

    public void sortFlowersByFreshness(Bouquet bouquet) {
        bouquet.getFlowers().sort(new FlowerFreshnessComparator());
        logger.info("Flowers in bouquet sorted by freshness level (descending).");
    }

    public List<Flower> findFlowersByStemLengthRange(Bouquet bouquet, double minLength, double maxLength) {
        if (minLength > maxLength) {
            logger.warn("minLength ({}) > maxLength ({}). Swapping bounds.", minLength, maxLength);
            double temp = minLength;
            minLength = maxLength;
            maxLength = temp;
        }

        List<Flower> result = new ArrayList<>();
        for (Flower flower : bouquet.getFlowers()) {
            double stem = flower.getStemLength();
            if (stem >= minLength && stem <= maxLength) {
                result.add(flower);
            }
        }
        logger.info("Found {} flower(s) within stem length range [{} .. {}] cm.",
                result.size(), minLength, maxLength);
        return result;
    }
}
