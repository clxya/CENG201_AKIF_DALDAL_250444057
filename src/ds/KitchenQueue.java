package ds;

import java.util.ArrayList;
import java.util.List;
import model.Order;

public class KitchenQueue {

    private static class Node {
        Order order;
        Node next;

        Node(Order order) {
            this.order = order;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    public void enqueue(Order order) {
        if (order == null) {
            return;
        }
        Node newNode = new Node(order);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    // Put the order back at the very front when undoing a completed one
    public void prepend(Order order) {
        if (order == null) {
            return;
        }
        Node newNode = new Node(order);
        if (front == null) {
            front = newNode;
            rear = newNode;
        } else {
            newNode.next = front;
            front = newNode;
        }
        size++;
    }

    public Order dequeue() {
        if (front == null) {
            return null;
        }
        Order firstOrder = front.order;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return firstOrder;
    }

    public boolean RemoveById(int orderId) {
        Node prev = null;
        Node curr = front;

        while (curr != null) {
            if (curr.order.getOrderId() == orderId) {
                if (prev == null) {
                    front = curr.next;
                } else {
                    prev.next = curr.next;
                }

                if (curr == rear) {
                    rear = prev;
                }
                size--;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }
        return false;
    }

    public Order peek() {
        if (front == null) {
            return null;
        }
        return front.order;
    }

    public List<Order> toList() {
        List<Order> result = new ArrayList<>();
        Node curr = front;
        while (curr != null) {
            result.add(curr.order);
            curr = curr.next;
        }
        return result;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}