abstract class Vehicle {
    private String brand; // Encapsulation

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public abstract void move(); // Abstraction
}

class Car extends Vehicle {
    public Car(String brand) { super(brand); }

    @Override
    public void move() { // Polymorphism
        System.out.println(getBrand() + " car drives on roads.");
    }
}

class Motorcycle extends Vehicle {
    public Motorcycle(String brand) { super(brand); }

    @Override
    public void move() {
        System.out.println(getBrand() + " motorcycle zooms through traffic.");
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle v1 = new Car("Toyota");
        Vehicle v2 = new Motorcycle("Yamaha");

        v1.move();
        v2.move();
    }
}