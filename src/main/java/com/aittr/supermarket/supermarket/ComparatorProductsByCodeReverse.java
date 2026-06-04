package com.aittr.supermarket.supermarket;

import java.util.Comparator;

public class ComparatorProductsByCodeReverse implements Comparator<Product> {
    @Override
    public int compare(Product p1, Product p2) {
        return Integer.compare(p2.getCode(), p1.getCode());
    }
}
