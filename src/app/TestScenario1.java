package app;

import java.util.List;
import model.MenuItem;
import model.Order;
import model.OrderItem;
import service.OrderManager;

//Test Scenario
//
//Add 5 orders to the list.
//
//Remove one order by ID.
//
//Search for one order by ID.
//
//Print the final list.






public class TestScenario1 {

    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        MenuItem burger = new MenuItem(1, "Burger", 220.0, true);
        MenuItem ayran = new MenuItem(2, "Ayran", 45.0, true);

        // 1. Add 5 orders
        for (int i = 1; i <= 5; i++) {
            manager.createAndQueueOrder(i, List.of(new OrderItem(burger, 1), new OrderItem(ayran, i)));
        }

        // 2. Remove one order by ID
        int removeId = 3;
        boolean removed = manager.cancelQueuedOrder(removeId);
        System.out.println("Removed #" + removeId + ": " + removed);

        // 3. Search for one order by ID
        int searchId = 4;
        Order found = null;
        for (Order o : manager.getKitchenQueueOrders()) {
            if (o.getOrderId() == searchId) {
                found = o;
                break;
            }
        }
        System.out.println("Search #" + searchId + ": " + (found != null ? found : "Not found"));

        // 4. Print final list
        System.out.println("--- Final Kitchen Queue ---");
        for (Order o : manager.getKitchenQueueOrders()) {
            System.out.println("#" + o.getOrderId() + " | Masa " + o.getTableNumber() + " | " + o.getTotalAmount() + " TL");
        }
    }
}
//In the project, addOrder, removeOrder, and findOrder equals to
//createAndQueueOrder / enqueue, cancelQueuedOrder / RemoveById (dequeue), and ID-based queue lookup, respectively.



