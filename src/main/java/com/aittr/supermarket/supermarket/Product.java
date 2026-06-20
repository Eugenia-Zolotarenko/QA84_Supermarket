package com.aittr.supermarket.supermarket;

import java.util.Objects;

public class Product implements Comparable<Product>{
    private String name;
    private int code;
    private String unit;
    private double price;
    private double quantity = 0.0;

    public Product(){}

    public Product(String name, int code, String unit, double price) {
        this.name = name;
        this.code = code;
        this.unit = unit;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name!=null && !name.isBlank()) {
            this.name = name;
        }
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        if(code>0) {
        this.code = code;
        }
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        if(unit!=null && !unit.isBlank()) {
            this.unit = unit;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if(price >0 ) {
            this.price = price;
                    //Math.floor(price * 100) / 100;
                    // we can control that price format has two decimal numbers here before
                    // saving in property or control in toString format of output
        }
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        if(quantity>0) {
            this.quantity = quantity;
        }
    }

    @Override
    public String toString() {
        return     "Name: "   + this.name
                + "| Code: "  + this.code
                + "| Price: " + Math.floor(this.price * 100) / 100
                // control that price format has two decimal numbers by output
                + "| Unit: "  + this.unit
                + "\nQuantity: " + this.quantity
                + "\n-----------------------------------------------";
    }

    @Override
    public int compareTo(Product other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (this.getClass() != obj.getClass()) //getClass return name of Class
            return false;
        Product other = (Product) obj;  // cast obj (type Object) to type Product
        return this.code == other.code;

//        if (o == null || getClass() != o.getClass()) return false;
//        Product product = (Product) o; //casting
//        return code == product.code;


    }
}
