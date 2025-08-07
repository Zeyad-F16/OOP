package models;

import Enums.FuelType;
import Enums.VehicleType;

import java.util.Map;

public abstract class Vehicle {
   public String registrationNumber;
    public VehicleType vehicleType; // e.g., Car, Motorcycle, Truck
    public FuelType fuelType;// Petrol, Diesel, Electric, Hybrid
    public boolean isAvailable;
    public Map<String, Object> features; // e.g., sunroof, cargo capacity, etc.
    public double price;

    public Vehicle(String regNum, VehicleType vehicleType, FuelType fuelType, Map<String, Object> feats , double price) {
        this.registrationNumber = regNum;
        this.vehicleType = vehicleType;
        this.fuelType = fuelType;
        this.isAvailable = true;
        this.features = feats;
        this.price = price;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public abstract double calcPrice();

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public FuelType getFuelType() {
        return fuelType;
    }

    public void setFuelType(FuelType fuelType) {
        this.fuelType = fuelType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public Map<String, Object> getFeatures() {
        return features;
    }

    public void setFeatures(Map<String, Object> features) {
        this.features = features;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
