package com.university.florist.creator;

import com.university.florist.factory.FlowerFactory;
import com.university.florist.factory.OrchidFactory;
import com.university.florist.factory.RoseFactory;
import com.university.florist.factory.TulipFactory;
import com.university.florist.model.Accessory;
import com.university.florist.model.Bouquet;
import com.university.florist.model.Flower;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class BouquetCreator {
    private static final Logger logger = LogManager.getLogger(BouquetCreator.class);
    private final Map<String, FlowerFactory> factories;

    public BouquetCreator() {
        this.factories = new HashMap<>();
        this.factories.put("ROSE", new RoseFactory());
        this.factories.put("TULIP", new TulipFactory());
        this.factories.put("ORCHID", new OrchidFactory());
    }

    public Bouquet createBouquetFromResource(String resourcePath) {
        Bouquet bouquet = new Bouquet();
        logger.info("Reading bouquet data from resource: {}", resourcePath);

        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(resourcePath);
        if (inputStream == null) {
            logger.error("Resource file not found: {}", resourcePath);
            return bouquet;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    continue;
                }
                parseLineAndAdd(line, lineNumber, bouquet);
            }
        } catch (IOException e) {
            logger.error("Error reading file {}: {}", resourcePath, e.getMessage());
        }

        logger.info("Bouquet assembly completed. Flowers: {}, Accessories: {}",
                bouquet.getFlowers().size(), bouquet.getAccessories().size());
        return bouquet;
    }

    private void parseLineAndAdd(String line, int lineNumber, Bouquet bouquet) {
        String[] parts = line.split(";");
        String type = parts[0].trim().toUpperCase();

        if ("ACCESSORY".equals(type)) {
            parseAccessory(parts, lineNumber, bouquet);
            return;
        }

        FlowerFactory factory = factories.get(type);
        if (factory == null) {
            logger.error("Line {}: Unknown entity type '{}'. Line ignored.", lineNumber, type);
            return;
        }

        if (parts.length < 6) {
            logger.error("Line {}: Insufficient fields for flower '{}'. Line ignored.", lineNumber, line);
            return;
        }

        try {
            String name = parts[1];
            double price = Double.parseDouble(parts[2].trim());
            int freshness = Integer.parseInt(parts[3].trim());
            double stemLength = Double.parseDouble(parts[4].trim());
            String extraParam = parts[5].trim();

            Flower flower = factory.createFlower(name, price, freshness, stemLength, extraParam);
            bouquet.getFlowers().add(flower);
        } catch (NumberFormatException e) {
            logger.error("Line {}: Number format error in '{}'. Line ignored.", lineNumber, line);
        }
    }

    private void parseAccessory(String[] parts, int lineNumber, Bouquet bouquet) {
        if (parts.length < 3) {
            logger.error("Line {}: Insufficient fields for ACCESSORY. Line ignored.", lineNumber);
            return;
        }
        try {
            String title = parts[1].trim();
            double price = Double.parseDouble(parts[2].trim());
            if (price < 0) {
                logger.warn("Line {}: Negative accessory price ({}). Resetting to 0.0.", lineNumber, price);
                price = 0.0;
            }
            bouquet.getAccessories().add(new Accessory(title, price));
            logger.debug("Added accessory: {}", title);
        } catch (NumberFormatException e) {
            logger.error("Line {}: Invalid price format for accessory. Line ignored.", lineNumber);
        }
    }
}
