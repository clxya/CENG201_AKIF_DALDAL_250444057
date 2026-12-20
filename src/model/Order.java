package model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    //variables
    private final int orderId;
    private final int tableNumber;
    //the variable that holds the timestamp when an order comes
    private final double createdAt;
    private final List<OrderItem> items = new ArrayList<>();

    //using the order status enum
    private OrderStatus status = OrderStatus.QUEUED;

    //constructor of order
    public Order(int orderId, int tableNumber, double createdAt) {
        this.orderId = orderId;
        this.tableNumber = tableNumber;
        this.createdAt = createdAt;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    //gets the total amount of the  order
    public double getTotalAmount() {
        double sum = 0.0;
        for (OrderItem item : items) {
            sum += item.getTotal();
        }
        return sum;
    }
//getter and setters
    public int getOrderId() { return orderId; }
    public int getTableNumber() { return tableNumber; }
    public double getCreatedAtEpochMs() { return createdAt; }
    public List<OrderItem> getItems() { return items; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}