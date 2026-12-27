package ds;
import model.Order;
import model.OrderStatus;

public class ActionStack {
    public record ActionSnapshot(String type, Order order, OrderStatus previousStatus) {}

    private static class Node {
        ActionSnapshot snapshot;
        Node next;

        Node(ActionSnapshot snapshot) {
            this.snapshot = snapshot;
        }
    }

    private Node top;
    private int size;

    //pushes new node to the stack
    public void push(ActionSnapshot snapshot){
        if (snapshot == null) {
            return;
        }
        Node node = new Node(snapshot);
        node.next = top;
        top = node;
        size++;
    }
//fuction that deletes the top node
    public ActionSnapshot pop(){
        if (top == null) {
            return null;
        }
        ActionSnapshot removed = top.snapshot;
        top = top.next;
        size--;
        return removed;
    }
//peek func
    public ActionSnapshot peek(){
        return top != null ? top.snapshot : null;
    }

    public boolean isEmpty(){
        return size ==0;
    }

    public int size(){
        return size ;
    }
}