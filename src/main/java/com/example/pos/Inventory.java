package com.example.pos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
    private Map<String, Product> products;

    public Inventory() {
        this.products = new HashMap<>();
    }

    public void addProduct(Product product) {
        products.put(product.getId(), product);
    }

    public Product findProduct(String productId) {
        return products.get(productId);
    }

    public void updateProductStock(String productId, int newStock) {
        Product product = findProduct(productId);
        if (product != null) {
            product.setStock(newStock);
        }
    }

    public void removeProduct(String productId) {
        products.remove(productId);
    }

    public List<Product> getLowStockProducts(int threshold) {
        List<Product> lowStockProducts = new ArrayList<>();
        for (Product product : products.values()) {
            if (product.getStock() <= threshold) {
                lowStockProducts.add(product);
            }
        }
        return lowStockProducts;
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }
}
