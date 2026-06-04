package com.aittr.supermarket.supermarket;

import java.util.ArrayList;

public class Supermarket {
    private String name;
    private String address;
    private ArrayList<Product> stock = new ArrayList<>();


    public Supermarket() {}

    public Supermarket(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void addProduct(Product p, double quantity){
        if(!stock.contains(p)) {
            p.setQuantity(quantity);
            stock.add(p);
            stock.sort(null);
        } else {
            for (Product pr: stock){
                if(pr.getCode() ==p.getCode()){
                    double q =pr.getQuantity();
                    q += quantity;
                    pr.setQuantity(q);
                    break;
                }
            }
        }
    }
    public void printProducts(){
        System.out.println("*********************************************\n");
        System.out.println("Supermarket: " + name);
        System.out.println("Address: " + address);
        System.out.println("\t\t\tStock: ");
        for (Product pr: stock){
            System.out.println(pr);
        }
        System.out.println("*********************************************\n");

    }

    public  void  removeProduct(int code, double quantity){
        for (Product pr: stock) {
            if(pr.getCode() == code) {
                double q = pr.getQuantity();
                q -= quantity;
                if (q<0)
                    q=0;
                pr.setQuantity(q);
                return;  //not break, we don't need other actions after for loop
            }
        }
        System.out.println(" _____________________________");
        System.out.println("| Wrong code ! ! ! ! ! " + code);
        System.out.println(" _____________________________");
    }

    public void reducePrice(int code, double percent){
        for(Product pr : stock) {
            if(pr.getCode() == code) {
                double price = pr.getPrice();
                double discount  = price*percent/100;
                price -= discount;
                pr.setPrice(price);
                return;
            }
        }
    }
    public void reducePriceForAll( double percent){
        for(Product pr : stock) {
                double price = pr.getPrice();
                double discount  = price*percent/100;
                price -= discount;
                pr.setPrice(price);
        }
    }

    public void sortProductsBy(int criteria){
        switch (criteria){
            case ISortingCriteria.SORT_BY_PRICE:
                ComparatorProductsByPrice comp1 = new ComparatorProductsByPrice();
                stock.sort(comp1);
                break;
            case ISortingCriteria.SORT_BY_PRICE_REVERSE:
                ComparatorProductsByPriceReverse comp4 = new ComparatorProductsByPriceReverse();
                stock.sort(comp4);
                break;
            case ISortingCriteria.SORT_BY_NAME:
                ComparatorProductsByName comp5 = new ComparatorProductsByName();
                stock.sort(comp5);
                break;
            case ISortingCriteria.SORT_BY_NAME_REVERSE:
               ComparatorProductsByNameReverse comp2 = new ComparatorProductsByNameReverse();
               stock.sort(comp2);
               break;
            case ISortingCriteria.SORT_BY_CODE:
                ComparatorProductsByCode comp6 = new ComparatorProductsByCode();
                stock.sort(comp6);
                break;
            case ISortingCriteria.SORT_BY_CODE_REVERSE:
                ComparatorProductsByCodeReverse comp3 = new ComparatorProductsByCodeReverse();
                stock.sort(comp3);
                break;
            case ISortingCriteria.SORT_BY_QUANTITY:
                ComparatorProductsByQuantity comp7 = new ComparatorProductsByQuantity();
                stock.sort(comp7);
                break;
            case ISortingCriteria.SORT_BY_QUANTITY_REVERSE:
                ComparatorProductsByQuantityReverse comp8 = new ComparatorProductsByQuantityReverse();
                stock.sort(comp8);
                break;
        }
    }

    public void findProduct(int code) {
        //System.out.println(code);
        for(Product pr: stock ) {
            if(pr.getCode() == code)  {
                System.out.println(pr);
                return;
            }
        }
        System.out.println(" _____________________________");
        System.out.println("| Wrong code ! ! ! ! ! " + code + " |");
        System.out.println(" _____________________________");
    }

    public void removeProductFromStock(int code){
        for (Product pr : stock) {
            if(pr.getCode() == code) {
                stock.remove(pr);
                return;
            }
        }
        System.out.println(" _____________________________");
        System.out.println("| Wrong code ! ! ! ! ! " + code + " |");
        System.out.println(" _____________________________");
    }

    public double totalCoast(){
        double sum = 0;
        for (Product pr: stock){
            sum += pr.getQuantity()*pr.getPrice();
        }
        return sum;
    }

}
