package models;

import Enums.FuelType;
import Enums.VehicleType;

import java.util.Map;

public class Car extends Vehicle{
    public Car(String regNum, VehicleType vehicleType, FuelType fuelType, Map<String, Object> feats, double price) {
        super(regNum, vehicleType, fuelType, feats, price);
    }

    @Override
    public double calcPrice() {
        if (features.containsKey("sunroof") && (Boolean) features.get("sunroof")) price += 10;
        return price;
    }
}
