package com.example.pos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class InventoryTest {

    private Inventory inventory;
    private Product product1;
    private Product product2;

    @BeforeEach
    public void setUp() {
        inventory = new Inventory();
        product1 = new Product("P001", "Laptop", 1200.00, 10);
        product2 = new Product("P002", "Mouse", 25.00, 5);
        inventory.addProduct(product1);
        inventory.addProduct(product2);
    }

    @Test
    public void testAddProduct() {
        Product product3 = new Product("P003", "Keyboard", 75.00, 20);
        inventory.addProduct(product3);
        assertEquals(product3, inventory.findProduct("P003"));
    }

    @Test
    public void testFindProduct() {
        assertEquals(product1, inventory.findProduct("P001"));
        assertNull(inventory.findProduct("P999"));
    }

    @Test
    public void testUpdateProductStock() {
        inventory.updateProductStock("P001", 5);
        assertEquals(5, inventory.findProduct("P001").getStock());
    }

    @Test
    public void testRemoveProduct() {
        inventory.removeProduct("P001");
        assertNull(inventory.findProduct("P001"));
    }

    @Test
    public void testGetLowStockProducts() {
        List<Product> lowStockProducts = inventory.getLowStockProducts(5);
        assertEquals(1, lowStockProducts.size());
        assertEquals(product2, lowStockProducts.get(0));
    }

    @Test
    public void testGetAllProducts() {
        assertEquals(2, inventory.getAllProducts().size());
    }
}
