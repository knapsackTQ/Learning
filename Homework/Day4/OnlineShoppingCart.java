//Create Product with ID, name and price. 
// Create ShoppingCart that stores Product objects in an ArrayList. 
// Implement addProduct(), displayProducts() and calculateTotal(). 
// Add at least three products.
package Homework.Day4;
import java.util.ArrayList;



public class OnlineShoppingCart {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(new Product(101, "Notebook", 3.99));
        cart.addProduct(new Product(102, "Pen", 1.49));
        cart.addProduct(new Product(103, "Backpack", 29.99));

        cart.displayProducts();
        System.out.printf("Total: $%.2f%n", cart.calculateTotal());
    }
}

class Product {
    private final int id;
    private final String name;
    private final double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Price: $%.2f", id, name, price);
    }

    public double getPrice() {
        return price;
    }
}

class ShoppingCart {
    private final ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void displayProducts() {
        for (Product product : products) {
            System.out.println(product);
        }
    }

    public double calculateTotal() {
        double total = 0.0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }
}
