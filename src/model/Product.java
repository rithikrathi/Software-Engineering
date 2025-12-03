package model;

public class Product {
    private int id;
    private String name;
    private double price;
    private int stockQuantity;
    private String category;
    private String size;
    private String color;

    public Product(int id, String name, double price, int stockQuantity,
                   String category, String size, String color) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.category = category;
        this.size = size;
        this.color = color;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
    public String getCategory() { return category; }
    public String getSize() { return size; }
    public String getColor() { return color; }

    public void reduceStock(int quantity) {
        this.stockQuantity -= quantity;
        if (this.stockQuantity < 0) {
            this.stockQuantity = 0;
        }
    }
}
