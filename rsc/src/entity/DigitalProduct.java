package entity;

public class DigitalProduct extends Product {

    private double size;

    public DigitalProduct(String id, String name, double price, double size) {
        super(id, name, price);
        this.size = size;
    }

    @Override
    public void displayInfo() {
        System.out.println("Digital Product");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Size: " + size + " MB");
    }

    @Override
    public Object getId() {
        return null;
    }
}