package inventory;

import Enums.VehicleType;
import models.Vehicle;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Inventory {
 private static List<Vehicle> vehicles = new ArrayList<>();

    public static void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public static List<Vehicle> getVehicles() {
        return vehicles;
    }

    public static boolean checkAvailability(VehicleType type, Map<String, Object> desiredFeatures) {
        for (Vehicle v : vehicles) {
            if (v.vehicleType.equals(type) && v.isAvailable) {
                boolean matches = true;
                for (String key : desiredFeatures.keySet()) {
                    if (!v.features.containsKey(key) || !v.features.get(key).equals(desiredFeatures.get(key))) {
                        matches = false;
                        break;
                    }
                }
                if (matches) {
                    return true;
                }
            }
        }
        return false;
    }


}
