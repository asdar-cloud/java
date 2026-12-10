package com.university.florist.model;

import java.util.ArrayList;
import java.util.List;

public class Bouquet {
    private final List<Flower> flowers;
    private final List<Accessory> accessories;

    public Bouquet() {
        this.flowers = new ArrayList<>();
        this.accessories = new ArrayList<>();
    }

    public Bouquet(List<Flower> flowers, List<Accessory> accessories) {
        this.flowers = new ArrayList<>(flowers);
        this.accessories = new ArrayList<>(accessories);
    }

    public List<Flower> getFlowers() {
        return flowers;
    }

    public List<Accessory> getAccessories() {
        return accessories;
    }
}
