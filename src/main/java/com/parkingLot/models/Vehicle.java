package com.parkingLot.models;
import java.util.Set;

abstract public class Vehicle {
    private final String licensePlate;
    private final Set<SpotType> allowedSpotStype;
    private final VehicleType vehicleType;

    public Vehicle(String licensePlate, Set<SpotType> allowedSpotStype, VehicleType vehicleType){
        this.licensePlate = licensePlate;
        this.allowedSpotStype = allowedSpotStype;
        this.vehicleType = vehicleType;
    }

    public Set<SpotType> getAllowedSpotStype(){
        return allowedSpotStype;
    }

    public String getLicensePlate(){
        return licensePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}

