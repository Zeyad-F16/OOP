import Enums.FuelType;
import Enums.VehicleType;

import models.Car;
import models.Truck;
import models.Vehicle;
import java.util.HashMap;
import java.util.Map;

import inventory.Inventory;

import static Enums.VehicleType.Truck;
import static VehicleOrderSystem.VehicleOrderSystem.placeOrder;

public class Main {
    public static void main(String[] args) {


        Vehicle v2 = new Truck("XYZ789", Truck, FuelType.Diesel, new HashMap<>(),1000);
        Inventory.addVehicle(v2);

        // Example order for a Car with sunroof and automatic transmission
        Map<String, Object> features = new HashMap<>();
        Vehicle v1 = new Car("ABC123", VehicleType.Car, FuelType.Petrol, features ,1000);

        Inventory.addVehicle(v1);
        features.put("sunroof", true);
        features.put("transmission", "Automatic");
        placeOrder(VehicleType.Car, features);

        // Example order for a Truck with cargo capacity 1500
        Map<String, Object> truckFeatures = new HashMap<>();
        truckFeatures.put("cargoCapacity", 1500);
        placeOrder(Truck, truckFeatures);

    }
}