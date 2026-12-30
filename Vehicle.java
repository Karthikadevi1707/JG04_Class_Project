
class Vehicle {
    private int vehicleId;
    private String brand;
    private String model;
    private String vehicleType;
    private double rentalPrice;
    private boolean available;

    Vehicle(int vehicleId, String brand, String model,
            String vehicleType, double rentalPrice, boolean available) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.vehicleType = vehicleType;
        this.rentalPrice = rentalPrice;
        this.available = available;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setRentalPrice(double rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Rental Price: " + rentalPrice);
        System.out.println("Available: " + available);
    }
}

class Car extends Vehicle {
    private int seatingCapacity;
    private String fuelType;

    Car(int id, String brand, String model, String type,
        double price, boolean available, int seatingCapacity,
        String fuelType) {

        super(id, brand, model, type, price, available);
        this.seatingCapacity = seatingCapacity;
        this.fuelType = fuelType;
    }

    public void displayCarDetails() {
        displayDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
        System.out.println("Fuel Type: " + fuelType);
    }
}

class Bike extends Vehicle {
    private int engineCapacity;
    private String bikeType;

    Bike(int id, String brand, String model, String type,
         double price, boolean available, int engineCapacity,
         String bikeType) {

        super(id, brand, model, type, price, available);
        this.engineCapacity = engineCapacity;
        this.bikeType = bikeType;
    }

    public void displayBikeDetails() {
        displayDetails();
        System.out.println("Engine Capacity: " + engineCapacity);
        System.out.println("Bike Type: " + bikeType);
    }
}

class Main {
    public static void main(String[] args) {

        Car c1 = new Car(101, "Toyota", "Innova",
                "Car", 2500, true, 7, "Diesel");

        Car c2 = new Car(102, "Hyundai", "i20",
                "Car", 1800, true, 5, "Petrol");

        Bike b1 = new Bike(201, "Royal Enfield", "Classic 350",
                "Bike", 1000, true, 350, "Cruiser");

        Bike b2 = new Bike(202, "Yamaha", "R15",
                "Bike", 800, true, 155, "Sports");

        System.out.println("----- CAR DETAILS -----");
        c1.displayCarDetails();

        System.out.println();
        c2.displayCarDetails();

        System.out.println("\n----- BIKE DETAILS -----");
        b1.displayBikeDetails();

        System.out.println();
        b2.displayBikeDetails();

        System.out.println("\n----- INHERITED GETTERS -----");
        System.out.println("Car Brand: " + c1.getBrand());
        System.out.println("Bike Model: " + b1.getModel());

        c1.setRentalPrice(3000);
        c2.setRentalPrice(2000);
        b1.setRentalPrice(1200);
        b2.setRentalPrice(900);

        c1.setAvailable(false);
        b1.setAvailable(false);

        System.out.println("\n----- UPDATED DETAILS -----");
        c1.displayCarDetails();

        System.out.println();
        c2.displayCarDetails();

        System.out.println();
        b1.displayBikeDetails();

        System.out.println();
        b2.displayBikeDetails();
    }
}
