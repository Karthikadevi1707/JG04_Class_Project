
class Vehicle {

    private int vehicleId;
    private String brand;
    private String model;
    private String vehicleType;
    private double rentalPrice;
    private boolean isAvailable;

    Vehicle() {
        vehicleId = 0;
        brand = "Unknown";
        model = "Unknown";
        vehicleType = "Car";
        rentalPrice = 0;
        isAvailable = false;
    }

    Vehicle(int id, String brand, String model,
            String type, double price, boolean available) {
        setVehicleId(id);
        setBrand(brand);
        setModel(model);
        setVehicleType(type);
        setRentalPrice(price);
        isAvailable = available;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(int id) {
        if (id > 0)
            vehicleId = id;
        else
            System.out.println("Invalid Vehicle ID");
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand != null && !brand.trim().isEmpty())
            this.brand = brand;
        else
            System.out.println("Invalid Brand");
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model != null && !model.trim().isEmpty())
            this.model = model;
        else
            System.out.println("Invalid Model");
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String type) {
        if (type != null &&
            (type.equalsIgnoreCase("Car") ||
             type.equalsIgnoreCase("Bike")))
            vehicleType = type;
        else
            System.out.println("Invalid Vehicle Type");
    }

    public double getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(double price) {
        if (price > 0)
            rentalPrice = price;
        else
            System.out.println("Invalid Rental Price");
    }

    public boolean getAvailability() {
        return isAvailable;
    }

    public void setAvailability(boolean available) {
        isAvailable = available;
    }

    public void displayDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Rental Price: " + rentalPrice);
        System.out.println("Available: " + isAvailable);
        System.out.println("--------------------------");
    }

    public void checkAvailability() {
        if (isAvailable)
            System.out.println("Vehicle is Available");
        else
            System.out.println("Vehicle is Not Available");
    }

    public void updateAvailability(boolean status) {
        isAvailable = status;
    }
}

