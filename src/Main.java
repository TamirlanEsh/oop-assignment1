import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Product[] products = new Product[5];

        products[0] = new Product();
        products[1] = new Product("Milk", "dairy", 500.0);
        products[2] = new Product();
        products[3] = new Product("Apple", "fruits",1100.0);
        products[4] = new Product("Banana", "fruits", 900.0);

        products[0].setName("Watermelon");
        products[0].setCategory("fruits");
        products[0].setPrice(160.0);

        products[2].setName("Cheese");
        products[2].setCategory("dairy");
        products[2].setPrice(1600.0);

        for (Product p : products)
        {
            System.out.println(p);
        }

    }

}