class Car {
    private String model;
    private String brand;
    private int year;
    private double price;
    private String color;
    private int quantity;

    Car(String model, String brand, int year, double price, String color, int quantity) {
        this.model = model;
        this.brand = brand;
        this.year = year;
        this.price = price;
        this.color = color;
        this.quantity = quantity;
    }

    String getModel()   { return model; }
    String getBrand()   { return brand; }
    int getYear()       { return year; }
    double getPrice()   { return price; }
    String getColor()   { return color; }
    int getQuantity()   { return quantity; }

    void setModel(String model)     { this.model = model; }
    void setBrand(String brand)     { this.brand = brand; }
    void setYear(int year)          { this.year = year; }
    void setPrice(double price)     { this.price = price; }
    void setColor(String color)     { this.color = color; }
    void setQuantity(int quantity)  { this.quantity = quantity; }

    void delivery(int amount) {
        if (amount > 0) {
            quantity += amount;
        }
    }

    void sell(int amount) {
        if (amount > 0 && amount <= quantity) {
            quantity -= amount;
        }
    }

    public String toString() {
        return "Car{model='" + model + "', brand='" + brand + "', year=" + year +
                ", price=" + price + ", color='" + color + "', quantity=" + quantity + "}";
    }
}

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Civic", "Honda", 2022, 24999.99, "Blue", 10);

        System.out.println("Initial: " + car.toString());

        car.sell(3);

        System.out.println("\nAfter sell(3):");
        System.out.println("Model: " + car.getModel());
        System.out.println("Brand: " + car.getBrand());
        System.out.println("Year: " + car.getYear());
        System.out.println("Price: " + car.getPrice());
        System.out.println("Color: " + car.getColor());
        System.out.println("Quantity: " + car.getQuantity());

        car.setColor("White");
        car.setPrice(23999.00);
        car.setModel("Civic Sport");

        car.delivery(5);

        System.out.println("\nAfter updates + delivery(5): " + car.toString());
    }
}
