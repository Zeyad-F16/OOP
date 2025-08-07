package VehicleOrderSystem;

import Enums.FuelType;
import Enums.VehicleType;
import models.Car;
import models.Truck;
import models.Vehicle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static Enums.VehicleType.Truck;
import static inventory.Inventory.checkAvailability;
import static inventory.Inventory.getVehicles;

public class VehicleOrderSystem {

      public VehicleOrderSystem(List<Vehicle> inventory) {
        // Initialize with some vehicles
        Map<String, Object> carFeatures = new HashMap<>();
        carFeatures.put("sunroof", true);
        carFeatures.put("transmission", "Automatic");
        inventory.add(new Car("ABC123", VehicleType.Car, FuelType.Petrol, carFeatures , 1500));

        Map<String, Object> truckFeatures = new HashMap<>();
        truckFeatures.put("cargoCapacity", 1500);
        inventory.add(new Truck("XYZ789", Truck, FuelType.Diesel, truckFeatures , 1500));
    }

    public static void placeOrder(VehicleType type, Map<String, Object> desiredFeatures) {
        if (checkAvailability(type, desiredFeatures)) {
            Vehicle v = reserveVehicle(type, desiredFeatures);
            double price = v.calcPrice();
            System.out.println("Vehicle reserved: " + v.registrationNumber);
            System.out.println("Total price: $" + price);
        } else {
            System.out.println("No available vehicle matches your criteria.");
        }
    }

    public static Vehicle reserveVehicle(VehicleType type, Map<String, Object> desiredFeatures) {
        for (Vehicle v : getVehicles()){
            if (checkAvailability(type, desiredFeatures)) {
                v.isAvailable = false;
                return v;
            }
        }
        return null;
    }

}
