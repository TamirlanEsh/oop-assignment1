import jdk.jfr.Category;

import javax.naming.Name;

public class Product {

    private int id;
    private String name;
    private String category;
    private double price;

    private static int idGenerator = 1;

    public int getId() {return id;}
    public String getName() {return name;}
    public String getCategory() {return category;}
    public double getPrice() {return price;}

    public void setName(String name) {this.name = name;}
    public void setCategory(String category) {this.category = category;}
    public void setPrice(Double price) {this.price = price;}

    public Product(String name, String category, double price) {
        setName(name);
        setCategory(category);
        setPrice(price);
        id = idGenerator++;
    }

    public Product() {
        setName("Undefined");
        setCategory("Undefined");
        setPrice(0.0);
        System.out.println("Undefined object was created");
        id = idGenerator++;
    }

    @Override
    public String toString() {return "ID: " + id + ", Name: " + name + ", Category: " + category + ", Price: " + price;}
}
