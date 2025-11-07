public class Main {
    public static void main(String[] args) {
        // Create Car object using constructor
        Car car1 = new Car("Model S", "Tesla", 2024, 79999.99, "Red", 10);

        // Print car details using toString()
        System.out.println(car1.toString());

        // Sell some cars
        car1.sell(3);

        // Print all fields using getters
        System.out.println("Model: " + car1.getModel());
        System.out.println("Brand: " + car1.getBrand());
        System.out.println("Year: " + car1.getYear());
        System.out.println("Price: $" + car1.getPrice());
        System.out.println("Color: " + car1.getColor());
        System.out.println("Quantity: " + car1.getQuantity());

        // Change some fields using setters
        car1.setColor("Black");
        car1.setPrice(74999.99);

        // Deliver more cars
        car1.delivery(5);

        // Print updated car details
        System.out.println("\nAfter updates:");
        System.out.println(car1.toString());
    }
}