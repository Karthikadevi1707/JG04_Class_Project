public class Main {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle();

        Vehicle v2 = new Vehicle(
            101, "Toyota", "Innova", "Car", 2500, true
        );

        Vehicle[] vehicles = new Vehicle[50];

        int count = 0;

        vehicles[count++] = v2;

        vehicles[count++] = new Vehicle(
            102, "Honda", "Activa", "Bike", 500, true
        );

        vehicles[count++] = new Vehicle(
            103, "Hyundai", "i20", "Car", 1800, false
        );

        vehicles[count++] = new Vehicle(
            104, "Royal Enfield", "Classic 350",
            "Bike", 1000, true
        );

        System.out.println("ALL VEHICLE DETAILS");

        for (int i = 0; i < count; i++) {
            vehicles[i].displayDetails();
        }

        System.out.println("AVAILABLE VEHICLES");

        for (int i = 0; i < count; i++) {
            if (vehicles[i].getAvailability()) {
                vehicles[i].displayDetails();
            }
        }

        int searchId = 103;
        boolean found = false;

        System.out.println("SEARCH VEHICLE");

        for (int i = 0; i < count; i++) {
            if (vehicles[i].getVehicleId() == searchId) {
                vehicles[i].displayDetails();
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Vehicle Not Found");

        System.out.println("UPDATE RENTAL PRICE");

        vehicles[0].setRentalPrice(3000);

        vehicles[0].updateAvailability(false);

        System.out.println("UPDATED VEHICLE DETAILS");

        vehicles[0].displayDetails();
    }
}
