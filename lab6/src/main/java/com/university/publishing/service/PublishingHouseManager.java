package com.university.publishing.service;

import com.university.publishing.interfaces.PrintPublication;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PublishingHouseManager {
    private static final Logger logger = LogManager.getLogger(PublishingHouseManager.class);
    private final List<PrintPublication> portfolio = new ArrayList<>();

    public void registerPublication(PrintPublication publication) {
        if (publication == null) {
            throw new IllegalArgumentException("Publication cannot be null.");
        }
        portfolio.add(publication);
        logger.info("Registered publication in portfolio: {}", publication.getTitle());
    }

    public void runStandardProductionPipeline(
            PrintPublication publication,
            String contractNumber,
            double amount,
            String notes,
            String layout,
            int copies
    ) {
        logger.info("--- Starting standard production pipeline for '{}' ---", publication.getTitle());
        publication.signContract(contractNumber, amount);
        publication.open();
        publication.edit(notes);
        publication.typeset(layout);
        publication.pay(amount);
        publication.sendToPrint(copies);
        logger.info("--- Pipeline finished for '{}' (Status: {}) ---", publication.getTitle(), publication.getStatus());
    }

    public List<PrintPublication> getPortfolio() {
        return Collections.unmodifiableList(portfolio);
    }
}
