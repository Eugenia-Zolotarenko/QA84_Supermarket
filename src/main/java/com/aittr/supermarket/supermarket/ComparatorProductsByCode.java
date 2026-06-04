package com.aittr.supermarket.supermarket;

import java.util.Comparator;

public class ComparatorProductsByCode implements Comparator<Product> {
    @Override
    public int compare(Product p1, Product p2) {
        return Integer.compare(p1.getCode(), p2.getCode());
    }
}
