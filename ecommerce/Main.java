package edu.ecommerce;

import edu.ecommerce.Order;

public class Main {
    public static void main(String[] args) {
        Order order = new Order("ORD-2024-001", "Budi Santoso");

        Order.OrderItem item1 = new Order.OrderItem("Laptop Asus ROG", 15000000, 1);
        Order.OrderItem item2 = new Order.OrderItem("Mouse Wireless Logitech", 250000, 2);
        Order.OrderItem item3 = new Order.OrderItem("Keyboard Mechanical", 750000, 1);

        Order.OrderItem[] items = {item1, item2, item3};

        double total = order.hitungTotal(items);

        order.tampilkanRincian(items);

        System.out.println("\n\n=== DEMO PESANAN KEDUA ===\n");

        Order order2 = new Order("ORD-2024-002", "Siti Rahayu");

        Order.OrderItem[] items2 = {
                new Order.OrderItem("Smartphone Samsung", 4500000, 1),
                new Order.OrderItem("Power Bank 10000mAh", 350000, 2),
                new Order.OrderItem("Screen Protector", 75000, 3)
        };
        order2.hitungTotal(items2);
        order2.tampilkanRincian(items2);
    }
}