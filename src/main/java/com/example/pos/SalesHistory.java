package com.example.pos;

import java.util.ArrayList;
import java.util.List;

public class SalesHistory {
    private List<Sale> sales;

    public SalesHistory() {
        this.sales = new ArrayList<>();
    }

    public void addSale(Sale sale) {
        sales.add(sale);
    }

    public List<Sale> getAllSales() {
        return sales;
    }
}
