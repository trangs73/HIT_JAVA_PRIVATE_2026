package org.example.dto;

public class ProductDTO {
    private String type;
    private String id;
    private String name;
    private double price;
    private int stock;
    private String author;
    private String brand;

    public ProductDTO(String type, String id, String name, double price, int stock, String author, String brand) {
        this.type = type;
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.author = author;
        this.brand = brand;
    }

    public ProductDTO() {
    }

    public String getType() {
        return type;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getAuthor() {
        return author;
    }

    public String getBrand() {
        return brand;
    }
}
