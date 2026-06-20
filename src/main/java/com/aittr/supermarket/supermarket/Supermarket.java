package com.aittr.supermarket.supermarket;

import java.io.*;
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
                if(pr.getCode() == p.getCode()){
                    double q =pr.getQuantity();
                    q += quantity;
                    pr.setQuantity(q);
                    break;
                }
            }
        }
    }

    public void populateStockList(){
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        while (true) {
            try {
                System.out.print("enter product's name >>> ");
                String name = br.readLine();
                System.out.print("enter product's code >>> ");
                String answer = br.readLine();
                int code = Integer.parseInt(answer);
                System.out.print("enter product's unit >>> ");
                String unit = br.readLine();
                System.out.print("enter product's price >>> ");
                answer = br.readLine();
                double price = Double.parseDouble(answer);
                System.out.print("enter product's quantity >>> ");
                answer = br.readLine();
                double quantity = Double.parseDouble(answer);

                Product product = new Product(name, code, unit, price);
                addProduct(product, quantity);

                System.out.print("do you want to add another product (y/n)? >>> ");
                answer = br.readLine();
                if (answer.equalsIgnoreCase("n")) {
                    br.close();
                    break;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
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
                return;  //not break, we don't need other actions after "for loop"
                        // break goes out from "for loop" and next code is executed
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

    public double totalCoastHW(){
        double total = 0;
        for (Product pr: stock){
            double price = pr.getPrice();
            double quantity = pr.getQuantity();
            total += price*quantity;
        }
        return total;
    }

    public void saveProductsToFile(String folderName, String fileName){
        String folderPath = System.getProperty("user.home")+ File.separator + folderName;
        String filePath = folderPath + File.separator + fileName;

        File fld = new File(folderPath);
        if (!fld.exists())
            fld.mkdirs();

        File fl = new File(filePath);
        if (!fl.exists()) {
            try {
                fl.createNewFile();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        try {
            FileWriter fw = new FileWriter(fl,true);
            BufferedWriter bw = new BufferedWriter(fw);
            for (Product product: stock){
                String line = product.getName()+"#"
                        +product.getCode()+"#"
                        +product.getUnit()+"#"
                        +product.getPrice()+"#"
                        +product.getQuantity();
                bw.write(line);
                bw.newLine();
            }
            bw.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void readProductsFromFile(String folderName, String fileName){
        if (fileName==null||fileName.isBlank()
                || folderName==null||folderName.isBlank()) {
            System.out.println("Incorrect file or folder name");
            return;
        }
        String folderPath = System.getProperty("user.home")+ File.separator + folderName;
        String filePath = folderPath + File.separator+ fileName;
        File fld = new File(folderPath);
        if (!fld.exists()){
            System.out.println("folder <<<" + folderName + ">>> doesn't exist" );
            return;
        }

        File fl = new File(filePath);
        if(!fl.exists()){
            System.out.println("file <<<" + fileName + ">>> doesn't exist");
            return;
        }
        try {
            FileReader fr = new FileReader(fl);
            BufferedReader br = new BufferedReader(fr);
            while (true){
                String line = br.readLine();
                if (line==null){
                    br.close();
                    break;
                }
                String[] ar = line.split("#");
                String name = ar[0];
                int code = Integer.parseInt(ar[1]);
                String unit = ar[2];
                double price = Double.parseDouble(ar[3]);
                double quantity = Double.parseDouble(ar[4]);

                Product product = new Product(name,code,unit,price);
                addProduct(product,quantity);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

/*
2.1 public void readProductsFromFile(ArrayList<Product> stock, String folderPath, String filename){}
2.1 public void saveProductsToFile(ArrayList<Product> stock, String folderPath, String filename){}
 */
