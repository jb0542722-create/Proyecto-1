package com.example.pos;

import java.util.Date;
import java.util.List;

public class Sale {
    private String saleId;
    private List<Product> items;
    private double totalAmount;
    private Date saleDate;

    public Sale(String saleId, List<Product> items) {
        this.saleId = saleId;
        this.items = items;
        this.totalAmount = calculateTotal();
        this.saleDate = new Date();
    }

    private double calculateTotal() {
        double total = 0;
        for (Product item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public String getSaleId() {
        return saleId;
    }

    public List<Product> getItems() {
        return items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public Date getSaleDate() {
        return saleDate;
    }

    @Override
    public String toString() {
        return "Sale{" +
                "saleId='" + saleId + '\'' +
                ", items=" + items +
                ", totalAmount=" + totalAmount +
                ", saleDate=" + saleDate +
                '}';
    }
}
