package com.company;


import java.util.HashMap;

class Product {
    int id;
    String name;
    double price;
    int quantity;

    Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println();
    }
}

class ProductCatalogue {
    HashMap<Integer, Product> catalogue = new HashMap<>();

    public void addProduct(Product p) {
        if (catalogue.containsKey(p.id)) {
            System.out.println("Product already exists");
        } else {
            catalogue.put(p.id, p);
            System.out.println("Product added");
        }
    }

    public void searchProduct(int id) {
        Product p = catalogue.get(id);

        if (p != null) {
            p.display();
        } else {
            System.out.println("Product not found");
        }
    }

    public void updatePrice(int id, double price) {
        Product p = catalogue.get(id);

        if (p != null && price >= 0) {
            p.price = price;
            System.out.println("Price updated");
        } else {
            System.out.println("Product not found or invalid price");
        }
    }

    public void removeProduct(int id) {
        if (catalogue.containsKey(id)) {
            catalogue.remove(id);
            System.out.println("Product removed");
        } else {
            System.out.println("Product not found");
        }
    }

    public void displayProducts() {
        for (Product p : catalogue.values()) {
            p.display();
        }
    }

    public class Question5 {
        public static void main(String[] args) {
            ProductCatalogue pc = new ProductCatalogue();

            pc.addProduct(new Product(101, "Laptop", 50000, 5));
            pc.addProduct(new Product(102, "Mouse", 700, 20));
            pc.addProduct(new Product(103, "Keyboard", 1200, 10));

            System.out.println("\nSearching Product:");
            pc.searchProduct(102);

            System.out.println("\nUpdating Price:");
            pc.updatePrice(102, 800);

            System.out.println("\nAll Products:");
            pc.displayProducts();

            System.out.println("Removing Product:");
            pc.removeProduct(103);
        }
    }
}
