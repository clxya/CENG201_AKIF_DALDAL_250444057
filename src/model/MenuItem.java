package model;

public class MenuItem {
    private final int id;
    private String name;
    private double price;
    private boolean available;

    //Constructor
    public MenuItem(int id,String name, double price,boolean available){
        this.id= id;
        this.name = name;
        this.price = price;
        this.available = available;
    }
    // getter and setter methods
    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setAvailable(boolean available) { this.available = available; }


}
