import com.aittr.supermarket.supermarket.ISortingCriteria;
import com.aittr.supermarket.supermarket.Product;
import com.aittr.supermarket.supermarket.Supermarket;

import java.util.ArrayList;

public class MainSupermarket {
    public static void main(String[] args) {

        Product p1  = new Product("Milk", 1001, "L", 1.49);
        Product p2  = new Product("Bread", 1002, "pcs", 2.19);
        Product p3  = new Product("Eggs", 1003, "dozen", 3.49);
        Product p4  = new Product("Butter", 1004, "kg", 5.99);
        Product p5  = new Product("Cheese", 1005, "kg", 8.49);
        Product p6  = new Product("Apples", 1006, "kg", 2.29);
        Product p7  = new Product("Bananas", 1007, "kg", 1.79);
        Product p8  = new Product("Rice", 1008, "kg", 2.99);
        Product p9  = new Product("Pasta", 1009, "kg", 1.89);
        Product p10 = new Product("Chicken Breast", 1010, "kg", 9.99);

        Supermarket lidl = new Supermarket("Lidl", "Herzel 20, Rehovort");
        lidl.populateStockList();
        lidl.printProducts();

        lidl.addProduct(p10, 24);
        lidl.addProduct(p9, 48);
        lidl.addProduct(p8, 70);
        lidl.addProduct(p7, 30);
        lidl.addProduct(p6, 45);
        lidl.addProduct(p5, 12);
        lidl.addProduct(p4, 30);
        lidl.addProduct(p3, 200);
        lidl.addProduct(p2, 70);
        lidl.addProduct(p1, 60);

        lidl.printProducts();
        lidl.saveProductsToFile("lidl", "products.txt");
        lidl.readProductsFromFile("lidl", "products.txt");
        System.out.println("products from file:");
        lidl.printProducts();

        Product p11 = new Product("Potato", 1011, "kg", 6.99);
        lidl.addProduct(p11, 20);

        Product p12 = new Product("Potato", 1011, "kg", 10.90);
        lidl.addProduct(p12, 35);

        lidl.printProducts();

        lidl.removeProduct(1011, 5);
        lidl.removeProduct(1011111, 5);
        lidl.printProducts();

        lidl.reducePrice(1011, 50);
        lidl.printProducts();

        lidl.sortProductsBy(ISortingCriteria.SORT_BY_PRICE);
        lidl.printProducts();

        lidl.sortProductsBy(ISortingCriteria.SORT_BY_CODE_REVERSE);
        lidl.printProducts();

        lidl.sortProductsBy(ISortingCriteria.SORT_BY_NAME_REVERSE);
        lidl.printProducts();

        lidl.findProduct(1005);
        lidl.findProduct(10005);

        lidl.removeProductFromStock(1001);
        lidl.sortProductsBy(ISortingCriteria.SORT_BY_CODE);
        lidl.printProducts();

        lidl.removeProductFromStock(10001);

        System.out.println("Total Coast: " + lidl.totalCoast() + "Euro");

        lidl.reducePriceForAll(10);
        lidl.printProducts();

        System.out.printf("Total coast HW: %.2f Euro\n",  lidl.totalCoastHW());

    }
}


/*
 public void findProduct(); print in frame
 if code is not in stock -> message "Wrong code"

 2. removeProductFromStock(int code);

 3. *** double totalCoast();
 count quantity and  coast (quantity*Price) then count total coast;

 4. reducePriceForAll (double percent);
 */


/*
Product
name (String)   Yogurt  Danone
code (int)      12334
unit (String)   200ml
price (double)   0.76
quantity(double) 30.0

set/get
to String
constructor

-------------
Supermarket

name (String)
address(String)
products(ArrayList<Product>)

set/get
to String
constructor

 addProduct(Product, quantity)
 printProductsList()
 removeProduct(code, quantity);
 sortProductsBy(criteria);
 findProduct();
 reducePrice(code, percent);
 double totalCost();
 reducePriceForAll(percent);


 */
