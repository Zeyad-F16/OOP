package models;

import Enums.FuelType;
import Enums.VehicleType;

import java.util.Map;

public class Motorcycle extends Vehicle{
    Motorcycle(String regNum, VehicleType vehicleType, FuelType fuelType, Map<String, Object> feats , double price) {
        super(regNum, vehicleType, fuelType, feats , price);
    }

    @Override
    public double calcPrice() {
        return price;
    }
}
