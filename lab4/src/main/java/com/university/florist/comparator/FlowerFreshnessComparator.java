package com.university.florist.comparator;

import com.university.florist.model.Flower;
import java.util.Comparator;

public class FlowerFreshnessComparator implements Comparator<Flower> {
    @Override
    public int compare(Flower f1, Flower f2) {
        return Integer.compare(f2.getFreshnessLevel(), f1.getFreshnessLevel());
    }
}
