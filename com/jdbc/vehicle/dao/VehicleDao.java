package com.jdbc.vehicle.dao;

import java.util.List;

import com.jdbc.vehicle.pojo.Vehicle;

public interface VehicleDao {

    void insertVehicle(Vehicle vehicle);

    List<Vehicle> showAllVehicles();

    Vehicle searchVehicleById(int vehicleId);

    void updateVehicle(Vehicle vehicle, int choice);

    void deleteVehicle(int vehicleId);

}