//linked list for menu

package ds;
import java.util.ArrayList;
import java.util.List;
import model.MenuItem;


public class MenuLinkedList {
    private static class Node {
        MenuItem data;
        Node prev;
        Node next;

        Node(MenuItem data) {
            this.data = data;
        }
    }
    private Node head;
    private Node tail;
    private int size;

    //function to add item to menu
    public void AddLast(MenuItem item){
        if(item == null){
            return;
        }
        Node node = new Node(item);
        if (tail== null){
            head = tail = node;

        }else{
            tail.next = node;
            node.prev = tail;
            tail= node;
        }
        size++;

    }
    //function for finding an item by its id
    public MenuItem FindById(int id){
        Node current = head;
        while (current != null){
            if (current.data.getId()== id){
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    //fuction for removing an item by its id
    public boolean RemoveById(int id){
        Node current = head;
        while (current !=null){
            if (current.data.getId()== id){
                if (current.prev != null){
                    current.prev.next = current.next;
                }else{
                    head = current.next;

                }
                if (current.next != null){
                    current.next.prev = current.prev;
                }else {
                    tail = current.prev;
                }

                current.next = null;
                current.prev = null;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    //function to print the menu
    public void PrintAll(){
        Node current = head;
        if (current == null){
            System.out.println("Empty is Menu");
            return;
        }
        while (current != null){
            MenuItem item = current.data;
            System.out.printf("#%d - %s (%.2f TL) [%s]%n",
                    item.getId(),
                    item.getName(),
                    item.getPrice(),
                    item.isAvailable() ? "Mevcut" : "Tükendi");
            current = current.next;
        }
    }

    public List<MenuItem> toList() {
        List<MenuItem> list = new ArrayList<>(size);
        Node current= head;
        while (current != null) {
            list.add(current.data);
            current = current.next;
        }
        return list;
    }

    public int size() {
        return size;
    }


}
