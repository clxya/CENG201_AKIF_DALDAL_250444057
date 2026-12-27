package service;

import ds.ActionStack;
import ds.KitchenQueue;
import ds.MenuLinkedList;
import ds.OrderSorter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.MenuItem;
import model.Order;
import model.OrderItem;
import model.OrderStatus;

public class OrderManager {
    private final MenuLinkedList menu = new MenuLinkedList();
    private final KitchenQueue kitchenQueue = new KitchenQueue();
    private final ActionStack undoStack = new ActionStack();
    private final List<Order> allOrders = new ArrayList<>();
    private int nextOrderId = 1;

    public void addMenuItem(int id, String name, double price) {
        menu.AddLast(new MenuItem(id, name, price, true));
    }

    public List<MenuItem> getMenuItems() {
        return menu.toList();
    }

    public List<Order> getKitchenQueueOrders() {
        return kitchenQueue.toList();
    }

    public Order createAndQueueOrder(int tableNumber, List<OrderItem> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Sepet boş olamaz.");
        }
        Order order = new Order(nextOrderId++, tableNumber, System.currentTimeMillis());
        for (OrderItem item : items) {
            order.addItem(item);
        }
        order.setStatus(OrderStatus.QUEUED);
        allOrders.add(order);
        kitchenQueue.enqueue(order);
        undoStack.push(new ActionStack.ActionSnapshot("CREATE", order, null));
        return order;
    }

    public Order completeNextOrder() {
        Order order = kitchenQueue.dequeue();
        if (order == null) {
            return null;
        }
        OrderStatus prev = order.getStatus();
        order.setStatus(OrderStatus.COMPLETED);
        undoStack.push(new ActionStack.ActionSnapshot("COMPLETE", order, prev));
        return order;
    }

    public boolean cancelQueuedOrder(int orderId) {
        boolean removed = kitchenQueue.RemoveById(orderId);
        if (!removed) {
            return false;
        }
        for (Order o : allOrders) {
            if (o.getOrderId() == orderId) {
                OrderStatus prev = o.getStatus();
                o.setStatus(OrderStatus.CANCELLED);
                undoStack.push(new ActionStack.ActionSnapshot("CANCEL", o, prev));
                return true;
            }
        }
        return false;
    }

    public String undoLastAction() {
        ActionStack.ActionSnapshot snap = undoStack.pop();
        if (snap == null) {
            return null;
        }
        Order order = snap.order();
        switch (snap.type()) {
            case "CREATE" -> {
                kitchenQueue.RemoveById(order.getOrderId());
                order.setStatus(OrderStatus.CANCELLED);
                return "Sipariş #" + order.getOrderId() + " oluşturma geri alındı.";
            }
            case "COMPLETE" -> {
                order.setStatus(snap.previousStatus() != null ? snap.previousStatus() : OrderStatus.QUEUED);
                kitchenQueue.prepend(order);
                return "Sipariş #" + order.getOrderId() + " tekrar mutfak sırasının başına alındı.";
            }
            case "CANCEL" -> {
                order.setStatus(snap.previousStatus() != null ? snap.previousStatus() : OrderStatus.QUEUED);
                kitchenQueue.enqueue(order);
                return "İptal edilen Sipariş #" + order.getOrderId() + " kuyruğa geri eklendi.";
            }
            default -> {
                return "İşlem geri alındı.";
            }
        }
    }

    public Order[] getOrdersSortedByAmountDesc() {
        Order[] arr = allOrders.toArray(new Order[0]);
        OrderSorter.mergeSort(arr, Comparator.comparingDouble(Order::getTotalAmount).reversed());
        return arr;
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(allOrders);
    }


}