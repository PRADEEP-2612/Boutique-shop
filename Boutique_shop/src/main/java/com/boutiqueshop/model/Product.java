package com.boutiqueshop.model;

public class Product {

    private int id;
    private String name;
    private double price;
    private String imagePath;
    private int categoryId;
    private String categoryName;

    // Constructor with all fields
    public Product(int id, String name, double price, String imagePath, int categoryId, String categoryName) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.imagePath = imagePath != null ? imagePath : "images/default.jpg";
        this.categoryId = categoryId;
        this.categoryName = categoryName != null ? categoryName : "Uncategorized";
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
}
