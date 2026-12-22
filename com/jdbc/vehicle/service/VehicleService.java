package com.jdbc.vehicle.service;

import java.util.List;
import java.util.Scanner;

import com.jdbc.vehicle.dao.VehicleDao;
import com.jdbc.vehicle.operation.VehicleDatabaseOperation;
import com.jdbc.vehicle.pojo.Vehicle;
import com.jdbc.vehicle.pojo.Car;
import com.jdbc.vehicle.pojo.Bike;

public class VehicleService {

    private VehicleDao vehicleDao;
    
    private Scanner sc = new Scanner(System.in);

    public VehicleService() {
        vehicleDao = new VehicleDatabaseOperation();
    }

    public void selectOperation() {

        int choice;

        do {

            System.out.println("\n===== Vehicle Management System =====\n");
            System.out.println("1. Insert Vehicle");
            System.out.println("2. Update Vehicle");
            System.out.println("3. Delete Vehicle");
            System.out.println("4. Show Vehicle By ID");
            System.out.println("5. Show All Vehicles");
            System.out.println("6. Exit");
            System.out.println();
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                insertVehicleDetails();
                break;

            case 2:
            	updateVehicleDetails();
                break;

            case 3:
            	deleteVehicleDetails();
                break;

            case 4:
            	showVehicleById();
                break;

            case 5:
            	showAllVehicles();
                break;

            case 6:
                System.out.println("Thank You!");
                System.out.println("***************************");
                break;

            default:
                System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }

    private void insertVehicleDetails() {
    	
        Vehicle vehicle = null;
        
        sc.nextLine();

        System.out.print("\nEnter Brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter Model: ");
        String model = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter Color: ");
        String color = sc.nextLine();
        
        System.out.println("\n1. Car");
        System.out.println("2. Bike");
        System.out.print("Select Vehicle Type: ");
        
        int type = sc.nextInt();

        if (type == 1) {

            Car car = new Car();

            car.setBrand(brand);
            car.setModel(model);
            car.setPrice(price);
            car.setColor(color);

            System.out.print("Enter Number Of Doors: ");
            car.setNumberOfDoors(sc.nextInt());

            sc.nextLine();

            System.out.print("Enter Transmission Type: ");
            car.setTransmissionType(sc.nextLine());

            System.out.print("Enter Fuel Type: ");
            car.setFuelType(sc.nextLine());

            vehicle = car;

        } else if (type == 2) {

            Bike bike = new Bike();

            bike.setBrand(brand);
            bike.setModel(model);
            bike.setPrice(price);
            bike.setColor(color);

            System.out.print("Enter Engine Capacity: ");
            bike.setEngineCapacity(sc.nextInt());

            sc.nextLine();

            System.out.print("Enter Bike Type: ");
            bike.setBikeType(sc.nextLine());

            System.out.print("Enter Fuel Type: ");
            bike.setFuelType(sc.nextLine());

            vehicle = bike;

        } else {
            System.out.println("Invalid Vehicle Type!");
            return;
        }
        System.out.println("************************************");
        vehicleDao.insertVehicle(vehicle);
    }
    
    private void updateVehicleDetails() {

        System.out.print("Enter Vehicle ID: ");
        int vehicleId = sc.nextInt();

        Vehicle vehicle = vehicleDao.showVehicleById(vehicleId);
        
        if (vehicle == null) {
            System.out.println("\nVehicle Not Found!");
            return;
        }

        System.out.println("\n===== Update Vehicle =====\n");
        System.out.println("1. Update Brand");
        System.out.println("2. Update Model");
        System.out.println("3. Update Price");
        System.out.println("4. Update Color");

        if (vehicle instanceof Car) {

            System.out.println("5. Update Number Of Doors");
            System.out.println("6. Update Transmission Type");
            System.out.println("7. Update Fuel Type");

        } else if (vehicle instanceof Bike) {

            System.out.println("5. Update Engine Capacity");
            System.out.println("6. Update Bike Type");
            System.out.println("7. Update Fuel Type");
        }

        System.out.print("Select Property To Update: ");
        int choice = sc.nextInt();

        sc.nextLine();

        switch (choice) {

        case 1:
            System.out.print("Enter New Brand: ");
            vehicle.setBrand(sc.nextLine());
            break;

        case 2:
            System.out.print("Enter New Model: ");
            vehicle.setModel(sc.nextLine());
            break;

        case 3:
            System.out.print("Enter New Price: ");
            vehicle.setPrice(sc.nextDouble());
            break;

        case 4:
            System.out.print("Enter New Color: ");
            vehicle.setColor(sc.nextLine());
            break;

        case 5:
            if (vehicle instanceof Car) {

                Car car = (Car) vehicle;
                System.out.print("Enter New Number Of Doors: ");
                car.setNumberOfDoors(sc.nextInt());

            } else {

                Bike bike = (Bike) vehicle;
                System.out.print("Enter New Engine Capacity: ");
                bike.setEngineCapacity(sc.nextInt());
            }
            break;

        case 6:
            if (vehicle instanceof Car) {

                Car car = (Car) vehicle;
                System.out.print("Enter New Transmission Type: ");
                car.setTransmissionType(sc.nextLine());

            } else {

                Bike bike = (Bike) vehicle;
                System.out.print("Enter New Bike Type: ");
                bike.setBikeType(sc.nextLine());
            }
            break;

        case 7:
            System.out.print("Enter New Fuel Type: ");

            if (vehicle instanceof Car) {
                ((Car) vehicle).setFuelType(sc.nextLine());
            } else {
                ((Bike) vehicle).setFuelType(sc.nextLine());
            }
            break;

        default:
            System.out.println("Invalid Choice!");
            return;
        }
        vehicleDao.updateVehicle(vehicle, choice);
    }
    
    private void deleteVehicleDetails() {

        System.out.print("Enter Vehicle ID: ");
        int vehicleId = sc.nextInt();
        vehicleDao.deleteVehicle(vehicleId);
    }
    
    private void showVehicleById() {

        System.out.print("Enter Vehicle ID: ");
        int vehicleId = sc.nextInt();

        Vehicle vehicle = vehicleDao.showVehicleById(vehicleId);
        
        if (vehicle == null) {
            System.out.println("\nVehicle Not Found!");
            return;
        }

        System.out.println("===== Vehicle Details =====\n");

        System.out.println("Vehicle ID: " + vehicle.getVehicleId());
        System.out.println("Brand: " + vehicle.getBrand());
        System.out.println("Model: " + vehicle.getModel());
        System.out.println("Price: " + vehicle.getPrice());
        System.out.println("Color: " + vehicle.getColor());

        if (vehicle instanceof Car) {

            Car car = (Car) vehicle;

            System.out.println("Vehicle Type: Car");
            System.out.println("Number Of Doors: " + car.getNumberOfDoors());
            System.out.println("Transmission Type: " + car.getTransmissionType());
            System.out.println("Fuel Type: " + car.getFuelType());

        } else if (vehicle instanceof Bike) {

            Bike bike = (Bike) vehicle;

            System.out.println("Vehicle Type: Bike");
            System.out.println("Engine Capacity: " + bike.getEngineCapacity());
            System.out.println("Bike Type: " + bike.getBikeType());
            System.out.println("Fuel Type: " + bike.getFuelType());
        }
    }
    
    private void showAllVehicles() {

        List<Vehicle> vehicleList = vehicleDao.showAllVehicles();

        if (vehicleList.isEmpty()) {
            System.out.println("No Vehicles Found!");
            return;
        }

        for (Vehicle vehicle : vehicleList) {

            System.out.println("--------------------------");

            if (vehicle instanceof Car) {

                Car car = (Car) vehicle;

                System.out.println("Vehicle Type: Car");
                System.out.println("Vehicle ID: " + car.getVehicleId());
                System.out.println("Brand: " + car.getBrand());
                System.out.println("Model: " + car.getModel());
                System.out.println("Price: " + car.getPrice());
                System.out.println("Color: " + car.getColor());
                System.out.println("Number Of Doors: " + car.getNumberOfDoors());
                System.out.println("Transmission Type: " + car.getTransmissionType());
                System.out.println("Fuel Type: " + car.getFuelType());

            } else if (vehicle instanceof Bike) {

                Bike bike = (Bike) vehicle;

                System.out.println("Vehicle Type: Bike");
                System.out.println("Vehicle ID: " + bike.getVehicleId());
                System.out.println("Brand: " + bike.getBrand());
                System.out.println("Model: " + bike.getModel());
                System.out.println("Price: " + bike.getPrice());
                System.out.println("Color: " + bike.getColor());
                System.out.println("Engine Capacity: " + bike.getEngineCapacity());
                System.out.println("Bike Type: " + bike.getBikeType());
                System.out.println("Fuel Type: " + bike.getFuelType());
            }
        }
    }
    
}