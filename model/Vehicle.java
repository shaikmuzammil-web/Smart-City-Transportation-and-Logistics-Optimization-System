package model;

public class Vehicle {

    public int vehicleId;
    public String ownerName;
    public String vehicleType;

    public Vehicle(int vehicleId, String ownerName, String vehicleType) {
        this.vehicleId = vehicleId;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }

    @Override
    public String toString() {
        return vehicleId + " " + ownerName + " " + vehicleType;
    }
}