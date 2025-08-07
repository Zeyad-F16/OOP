package models;

import Enums.FuelType;
import Enums.VehicleType;

import java.util.Map;

public class Truck extends Vehicle {

    public Truck(String regNum, VehicleType vehicleType, FuelType fuelType, Map<String, Object> feats, double price) {
        super(regNum, vehicleType, fuelType, feats , price);
    }

    @Override
    public double calcPrice() {
        if (features.containsKey("cargoCapacity")) price += ((int) features.get("cargoCapacity")) * 0.05;
        return price;
    }
}
