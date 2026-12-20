package com.jdbc.vehicle.main;

import com.jdbc.vehicle.service.VehicleService;

public class MainClass {

    public static void main(String[] args) {

        VehicleService vehicleService = new VehicleService();

        vehicleService.selectOperation();

    }
}