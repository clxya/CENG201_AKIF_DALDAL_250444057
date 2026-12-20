package model;

public class OrderItem {
    private final MenuItem menuItem;
    private int quantity;

    //constructor
    public OrderItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    //Get the total price
    public double getTotal() {
        return menuItem.getPrice() * quantity;
    }

    //getter methods
    public MenuItem getMenuItem() { return menuItem; }
    public int getQuantity() { return quantity; }

}
