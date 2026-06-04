package com.aittr.supermarket.supermarket;

import java.util.Comparator;

public class ComparatorProductsByPriceReverse implements Comparator<Product> {

    @Override
    public int compare(Product p1, Product p2) {
        return Double.compare(p2.getPrice(),p1.getPrice());
    }
}
