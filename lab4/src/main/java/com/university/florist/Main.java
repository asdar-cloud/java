// Цветочница. Определить иерархию цветов. Создать несколько
// объектов-цветов. Собрать букет (используя аксессуары) с определением его
// стоимости. Провести сортировку цветов в букете на основе уровня свежести.
// Найти цветок в букете, соответствующий заданному диапазону длин стеблей.

package com.university.florist;

import com.university.florist.creator.BouquetCreator;
import com.university.florist.model.Accessory;
import com.university.florist.model.Bouquet;
import com.university.florist.model.Flower;
import com.university.florist.service.BouquetService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("=== Florist Application Started ===");

        BouquetCreator creator = new BouquetCreator();
        Bouquet bouquet = creator.createBouquetFromResource("flowers_data.txt");

        BouquetService service = new BouquetService();

        logger.info("--- Assembled Bouquet Contents ---");
        for (Flower flower : bouquet.getFlowers()) {
            logger.info("  {}", flower);
        }
        for (Accessory accessory : bouquet.getAccessories()) {
            logger.info("  {}", accessory);
        }

        double totalCost = service.calculateTotalCost(bouquet);
        logger.info("Total Bouquet Cost: {}", String.format("%.2f", totalCost));

        service.sortFlowersByFreshness(bouquet);
        logger.info("--- Flowers After Sorting by Freshness ---");
        for (Flower flower : bouquet.getFlowers()) {
            logger.info("  {}", flower);
        }

        double minStem = 40.0;
        double maxStem = 55.0;
        List<Flower> matchingFlowers = service.findFlowersByStemLengthRange(bouquet, minStem, maxStem);
        logger.info("--- Flowers with Stem Length in [{}, {}] cm ---", minStem, maxStem);
        for (Flower flower : matchingFlowers) {
            logger.info("  {}", flower);
        }

        logger.info("=== Florist Application Finished ===");
    }
}
