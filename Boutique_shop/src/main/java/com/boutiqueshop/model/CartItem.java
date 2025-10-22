package com.boutiqueshop.model;

public class CartItem {
    private int productId;
    private String name;
    private double price;
    private String imagePath;
    private int quantity;
    private double subtotal; // add this

    public CartItem(int productId, String name, double price, String imagePath, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
        this.quantity = quantity;
        this.subtotal = price * quantity;
    }

    // getters and setters
    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getImagePath() { return imagePath; }
    public int getQuantity() { return quantity; }
    public double getSubtotal() { return subtotal; }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.subtotal = this.price * this.quantity; // automatically update subtotal
    }

    public void setSubtotal(double subtotal) { this.subtotal = subtotal; } // optional if needed
}
