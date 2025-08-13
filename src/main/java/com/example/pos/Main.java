package com.example.pos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    private static Inventory inventory = new Inventory();
    private static SalesHistory salesHistory = new SalesHistory();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Add some dummy data
        inventory.addProduct(new Product("P001", "Laptop", 1200.00, 10));
        inventory.addProduct(new Product("P002", "Mouse", 25.00, 50));
        inventory.addProduct(new Product("P003", "Keyboard", 75.00, 30));

        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    findProduct();
                    break;
                case 3:
                    updateStock();
                    break;
                case 4:
                    removeProduct();
                    break;
                case 5:
                    viewAllProducts();
                    break;
                case 6:
                    viewLowStockProducts();
                    break;
                case 7:
                    makeSale();
                    break;
                case 8:
                    viewSalesHistory();
                    break;
                case 9:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Point of Sale System ---");
        System.out.println("1. Add Product");
        System.out.println("2. Find Product");
        System.out.println("3. Update Stock");
        System.out.println("4. Remove Product");
        System.out.println("5. View All Products");
        System.out.println("6. View Low Stock Products");
        System.out.println("7. Make a Sale");
        System.out.println("8. View Sales History");
        System.out.println("9. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addProduct() {
        System.out.print("Enter product ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter product price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter product stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine(); // consume newline

        inventory.addProduct(new Product(id, name, price, stock));
        System.out.println("Product added successfully.");
    }

    private static void findProduct() {
        System.out.print("Enter product ID to find: ");
        String id = scanner.nextLine();
        Product product = inventory.findProduct(id);
        if (product != null) {
            System.out.println("Product found: " + product);
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void updateStock() {
        System.out.print("Enter product ID to update stock: ");
        String id = scanner.nextLine();
        System.out.print("Enter new stock quantity: ");
        int stock = scanner.nextInt();
        scanner.nextLine(); // consume newline

        inventory.updateProductStock(id, stock);
        System.out.println("Stock updated successfully.");
    }



    private static void removeProduct() {
        System.out.print("Enter product ID to remove: ");
        String id = scanner.nextLine();
        inventory.removeProduct(id);
        System.out.println("Product removed successfully.");
    }

    private static void viewAllProducts() {
        System.out.println("\n--- All Products ---");
        inventory.getAllProducts().forEach(System.out::println);
    }

    private static void viewLowStockProducts() {
        System.out.print("Enter stock threshold: ");
        int threshold = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.println("\n--- Low Stock Products (<= " + threshold + ") ---");
        inventory.getLowStockProducts(threshold).forEach(System.out::println);
    }

    private static void makeSale() {
        List<Product> saleItems = new ArrayList<>();
        while (true) {
            System.out.print("Enter product ID to sell (or 'done' to finish): ");
            String id = scanner.nextLine();
            if (id.equalsIgnoreCase("done")) {
                break;
            }

            Product product = inventory.findProduct(id);
            if (product != null && product.getStock() > 0) {
                saleItems.add(product);
                product.setStock(product.getStock() - 1); // Decrement stock
                System.out.println("Added to sale: " + product.getName());
            } else if (product == null) {
                System.out.println("Product not found.");
            } else {
                System.out.println("Product out of stock.");
            }
        }

        if (!saleItems.isEmpty()) {
            String saleId = UUID.randomUUID().toString();
            Sale sale = new Sale(saleId, saleItems);
            salesHistory.addSale(sale);
            System.out.println("\n--- Sale Summary ---");
            System.out.println("Sale ID: " + sale.getSaleId());
            System.out.println("Items: ");
            sale.getItems().forEach(item -> System.out.println("- " + item.getName()));
            System.out.printf("Total Amount: $%.2f%n", sale.getTotalAmount());

            System.out.print("Enter amount paid: ");
            double amountPaid = scanner.nextDouble();
            scanner.nextLine();
            System.out.printf("Change: $%.2f%n", amountPaid - sale.getTotalAmount());
        } else {
            System.out.println("No items in the sale.");
        }
    }

    private static void viewSalesHistory() {
        System.out.println("\n--- Sales History ---");
        salesHistory.getAllSales().forEach(System.out::println);
    }
}
