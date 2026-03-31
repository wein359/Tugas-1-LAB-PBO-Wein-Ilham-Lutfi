package edu.ecommerce;

public class Order {
    private String orderId;
    private String customerName;
    private double total;

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.total = 0.0;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double hitungTotal(OrderItem[] items) {
        double totalAmount = 0.0;
        for (OrderItem item : items) {
            totalAmount += item.getSubtotal();
        }
        this.total = totalAmount;
        return totalAmount;
    }

    public void tampilkanRincian(OrderItem[] items) {
        System.out.println("=========================================");
        System.out.println("          RINCIAN PESANAN               ");
        System.out.println("=========================================");
        System.out.println("Order ID      : " + orderId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("-----------------------------------------");
        System.out.printf("%-20s %-10s %-10s %-15s%n",
                "Product Name", "Price", "Qty", "Subtotal");
        System.out.println("-----------------------------------------");

        for (OrderItem item : items) {
            System.out.printf("%-20s Rp%-9.2f %-10d Rp%-12.2f%n",
                    item.getProductName(),
                    item.getPrice(),
                    item.getQuantity(),
                    item.getSubtotal());
        }

        System.out.println("-----------------------------------------");
        System.out.printf("TOTAL PESANAN : Rp%.2f%n", total);
        System.out.println("=========================================");
    }

    public static class OrderItem {
        private String productName;
        private double price;
        private int quantity;

        public OrderItem(String productName, double price, int quantity) {
            this.productName = productName;
            this.price = price;
            this.quantity = quantity;
        }

        public String getProductName() {
            return productName;
        }

        public double getPrice() {
            return price;
        }

        public int getQuantity() {
            return quantity;
        }

        public double getSubtotal() {
            return price * quantity;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }
}