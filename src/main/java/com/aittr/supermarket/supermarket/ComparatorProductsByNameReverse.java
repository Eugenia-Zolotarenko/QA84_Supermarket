package com.aittr.supermarket.supermarket;

import java.util.Comparator;

public class ComparatorProductsByNameReverse implements Comparator<Product> {
    @Override
    public int compare(Product p1, Product p2) {
        return p2.getName().compareToIgnoreCase(p1.getName());
    }
}

