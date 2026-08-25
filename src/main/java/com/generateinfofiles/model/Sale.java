package com.generateinfofiles.model;

import java.time.LocalDate;

public class Sale {
    private final String saleId;
    private final String sellerId;
    private final String productId;
    private final int quantity;
    private final double unitPrice;
    private final double total;
    private final LocalDate date;

    public Sale(String saleId, String sellerId, String productId,
                int quantity, double unitPrice, double total, LocalDate date) {
        this.saleId = saleId;
        this.sellerId = sellerId;
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.total = total;
        this.date = date;
    }

    public String getSaleId()    { return saleId; }
    public String getSellerId()  { return sellerId; }
    public String getProductId() { return productId; }
    public int getQuantity()     { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public double getTotal()     { return total; }
    public LocalDate getDate()   { return date; }

    @Override
    public String toString() {
        return String.format("Sale{id='%s', seller='%s', product='%s', qty=%d, total=%.2f, date=%s}",
                saleId, sellerId, productId, quantity, total, date);
    }
}