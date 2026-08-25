package com.generateinfofiles.model;

public class Product {
    private final String id;
    private final String name;
    private final String category;
    private final double unitPrice;
    private final int stock;

    public Product(String id, String name, String category, double unitPrice, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.unitPrice = unitPrice;
        this.stock = stock;
    }

    public String getId()        { return id; }
    public String getName()      { return name; }
    public String getCategory()  { return category; }
    public double getUnitPrice() { return unitPrice; }
    public int getStock()        { return stock; }

    @Override
    public String toString() {
        return String.format("Product{id='%s', name='%s', category='%s', price=%.2f, stock=%d}",
                id, name, category, unitPrice, stock);
    }
}