package com.university.florist;

import com.university.florist.creator.BouquetCreator;
import com.university.florist.factory.FlowerFactory;
import com.university.florist.factory.OrchidFactory;
import com.university.florist.factory.RoseFactory;
import com.university.florist.factory.TulipFactory;
import com.university.florist.model.Accessory;
import com.university.florist.model.Bouquet;
import com.university.florist.model.Flower;
import com.university.florist.model.Orchid;
import com.university.florist.model.Rose;
import com.university.florist.model.Tulip;
import com.university.florist.service.BouquetService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FloristAppTest {

    private BouquetService service;

    @BeforeEach
    void setUp() {
        service = new BouquetService();
    }

    @Test
    void testFactoriesValidCreation() {
        FlowerFactory roseFactory = new RoseFactory();
        Flower rose = roseFactory.createFlower("Grand Prix", 15.0, 9, 65.0, "true");
        assertInstanceOf(Rose.class, rose);
        assertEquals("Grand Prix", rose.getName());
        assertEquals(15.0, rose.getPrice());
        assertEquals(9, rose.getFreshnessLevel());
        assertEquals(65.0, rose.getStemLength());
        assertTrue(((Rose) rose).hasThorns());

        FlowerFactory tulipFactory = new TulipFactory();
        Flower tulip = tulipFactory.createFlower("Barcelona", 6.5, 8, 35.0, "false");
        assertInstanceOf(Tulip.class, tulip);
        assertFalse(((Tulip) tulip).isDoublePetaled());

        FlowerFactory orchidFactory = new OrchidFactory();
        Flower orchid = orchidFactory.createFlower("Vanda", 30.0, 10, 50.0, "3");
        assertInstanceOf(Orchid.class, orchid);
        assertEquals(3, ((Orchid) orchid).getBranchCount());
    }

    @Test
    void testFactoriesSanitizeInvalidInputs() {
        FlowerFactory orchidFactory = new OrchidFactory();
        Flower sanitized = orchidFactory.createFlower("   ", -20.0, 99, -5.0, "invalid_int");

        assertEquals("Unnamed Flower", sanitized.getName());
        assertEquals(10.0, sanitized.getPrice());
        assertEquals(5, sanitized.getFreshnessLevel());
        assertEquals(40.0, sanitized.getStemLength());
        assertEquals(1, ((Orchid) sanitized).getBranchCount());
    }

    @Test
    void testCalculateTotalCost() {
        Bouquet bouquet = new Bouquet(
                List.of(
                        new Rose("R1", 10.0, 8, 50.0, true),
                        new Tulip("T1", 5.5, 7, 30.0, false)
                ),
                List.of(
                        new Accessory("Ribbon", 2.5),
                        new Accessory("Paper", 3.0)
                )
        );

        assertEquals(21.0, service.calculateTotalCost(bouquet), 0.001);
    }

    @Test
    void testSortFlowersByFreshness() {
        Flower f1 = new Rose("Low", 10.0, 3, 50.0, true);
        Flower f2 = new Tulip("High", 5.0, 10, 35.0, false);
        Flower f3 = new Orchid("Mid", 20.0, 6, 45.0, 2);

        Bouquet bouquet = new Bouquet(List.of(f1, f2, f3), List.of());
        service.sortFlowersByFreshness(bouquet);

        List<Flower> sorted = bouquet.getFlowers();
        assertEquals("High", sorted.get(0).getName());
        assertEquals("Mid", sorted.get(1).getName());
        assertEquals("Low", sorted.get(2).getName());
    }

    @Test
    void testFindFlowersByStemLengthRange() {
        Flower shortFlower = new Tulip("Short", 5.0, 8, 30.0, false);
        Flower midFlower = new Orchid("Mid", 20.0, 9, 45.0, 2);
        Flower longFlower = new Rose("Long", 12.0, 7, 70.0, true);

        Bouquet bouquet = new Bouquet(List.of(shortFlower, midFlower, longFlower), List.of());

        List<Flower> found = service.findFlowersByStemLengthRange(bouquet, 40.0, 50.0);
        assertEquals(1, found.size());
        assertEquals("Mid", found.get(0).getName());

        List<Flower> swappedBounds = service.findFlowersByStemLengthRange(bouquet, 50.0, 40.0);
        assertEquals(1, swappedBounds.size());
    }

    @Test
    void testCreatorReadsAndFiltersResourceFile() {
        BouquetCreator creator = new BouquetCreator();
        Bouquet bouquet = creator.createBouquetFromResource("flowers_data.txt");

        assertEquals(5, bouquet.getFlowers().size());
        assertEquals(3, bouquet.getAccessories().size());

        Bouquet emptyBouquet = creator.createBouquetFromResource("non_existent_file.txt");
        assertTrue(emptyBouquet.getFlowers().isEmpty());
    }
}
