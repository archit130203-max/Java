
package com.company;

import java.util.HashMap;

class CartProduct {
    int id;
    String name;
    double price;

    CartProduct(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class CartItem {
    CartProduct product;
    int quantity;

    CartItem(CartProduct product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
}

class ShoppingCart {

    private HashMap<Integer, CartItem> cart = new HashMap<>();

    // Add product to cart
    public void addProduct(CartProduct p, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity");
            return;
        }

        if (cart.containsKey(p.id)) {
            CartItem item = cart.get(p.id);
            item.quantity = item.quantity + quantity;
        } else {
            cart.put(p.id, new CartItem(p, quantity));
        }

        System.out.println("Product added to cart");
    }

    // Update product quantity
    public void updateQuantity(int id, int quantity) {

        if (!cart.containsKey(id)) {
            System.out.println("Product not found");
        } else if (quantity <= 0) {
            System.out.println("Invalid quantity");
        } else {
            cart.get(id).quantity = quantity;
            System.out.println("Quantity updated");
        }
    }

    // Remove product
    public void removeProduct(int id) {

        if (cart.containsKey(id)) {
            cart.remove(id);
            System.out.println("Product removed");
        } else {
            System.out.println("Product not found");
        }
    }

    // Calculate subtotal
    public double calculateTotal() {

        double total = 0;

        for (CartItem item : cart.values()) {
            total = total + item.product.price * item.quantity;
        }

        return total;
    }

    // Display cart and bill
    public void displayCart() {

        double subtotal = calculateTotal();
        double discount = 0;

        if (subtotal >= 5000) {
            discount = subtotal * 0.10;
        } else if (subtotal >= 1000) {
            discount = subtotal * 0.05;
        }

        double finalAmount = subtotal - discount;

        System.out.println("\nProduct  Quantity  Amount");

        for (CartItem item : cart.values()) {

            double amount = item.product.price * item.quantity;

            System.out.println(item.product.name + "    "
                    + item.quantity + "    "
                    + amount);
        }

        System.out.println("----------------------------------");
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
    }
}

// Main class
public class Question10 {

    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart();

        CartProduct p1 = new CartProduct(101, "Keyboard", 800);
        CartProduct p2 = new CartProduct(102, "Mouse", 700);

        cart.addProduct(p1, 2);
        cart.addProduct(p2, 1);

        cart.displayCart();
    }
}
