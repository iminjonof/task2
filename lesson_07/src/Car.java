public class Car {
    private String model;
    private String brand;
    private int year;
    private double price;
    private String color;
    private int quantity;

    public Car(String model, String brand, int year, double price, String color, int quantity) {
        this.model = model;
        this.brand = brand;
        this.year = year;
        this.price = price;
        this.color = color;
        this.quantity = quantity;
    }


    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    public void delivery(int numberDelivered) {
        if (numberDelivered > 0) {
            quantity += numberDelivered;
            System.out.println(numberDelivered + " cars delivered. New quantity: " + quantity);
        } else {
            System.out.println("Invalid delivery quantity!");
        }
    }


    public void sell(int numberSold) {
        if (numberSold > 0 && numberSold <= quantity) {
            quantity -= numberSold;
            System.out.println(numberSold + " cars sold. Remaining quantity: " + quantity);
        } else {
            System.out.println("Invalid sale quantity!");
        }
    }


    @Override
    public String toString() {
        return "Car Details:\n" +
                "Model: " + model + "\n" +
                "Brand: " + brand + "\n" +
                "Year: " + year + "\n" +
                "Price: $" + price + "\n" +
                "Color: " + color + "\n" +
                "Quantity: " + quantity + "\n";
    }
}