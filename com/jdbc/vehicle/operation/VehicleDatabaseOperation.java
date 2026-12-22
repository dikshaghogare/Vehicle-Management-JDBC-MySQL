package com.jdbc.vehicle.operation;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.jdbc.vehicle.dao.VehicleDao;
import com.jdbc.vehicle.pojo.Bike;
import com.jdbc.vehicle.pojo.Car;
import com.jdbc.vehicle.pojo.Vehicle;

public class VehicleDatabaseOperation implements VehicleDao {

	private Connection connection = null;
	private PreparedStatement preparedStatement = null;
	private Statement statement = null;
	private ResultSet resultSet = null;

	private String databaseDriver = null;
	private String databaseURL = null;
	private String databaseName = null;
	private String databaseUsername = null;
	private String databasePassword = null;

	public void readDatabaseFile() {

		Properties properties = new Properties();
		FileInputStream fileInputStream = null;
		File file = new File("db_info.properties");

		if (!file.exists()) {
			System.out.println("\nDatabase configuration file not found!\n");
			return;
		}

		try {
			fileInputStream = new FileInputStream(file);
			properties.load(fileInputStream);

			databaseDriver = properties.getProperty("databaseDriver");
			databaseURL = properties.getProperty("databaseURL");
			databaseName = properties.getProperty("databaseName");
			databaseUsername = properties.getProperty("databaseUsername");
			databasePassword = properties.getProperty("databasePassword");

		} catch (FileNotFoundException e) {
			System.out.println(e);
		} catch (IOException e) {
			System.out.println(e);
		}
	}

	private void openConnection() {

		readDatabaseFile();
		if (databaseDriver == null) {
			System.out.println("\nDatabase driver is not configured.\n");
			return;
		}

		try {
			Class.forName(databaseDriver);
			connection = DriverManager.getConnection
					(databaseURL + databaseName, databaseUsername, databasePassword);
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		} catch (SQLException e) {
			System.out.println(e);
		}
	}
	
	private void closeConnection() {
		try {
			if (resultSet != null)
				resultSet.close();
			if (preparedStatement != null)
				preparedStatement.close();
			if (statement != null)
				statement.close();
			if (connection != null)
				connection.close();
		} catch (SQLException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		}
	}

	@Override
	public void insertVehicle(Vehicle vehicle) {

		openConnection();
		if (connection == null) {
			System.out.println("Database Connection Failed!");
			return;
		}

		if (!(vehicle instanceof Car) && !(vehicle instanceof Bike)) {
			System.out.println("Invalid Vehicle Type!");
			return;
		}

		String query = "INSERT INTO vehicles VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		
		try {

			preparedStatement = connection.prepareStatement(query);

			preparedStatement.setNull(1, Types.INTEGER);
			preparedStatement.setString(2, vehicle instanceof Car ? "Car" : "Bike");

			preparedStatement.setString(3, vehicle.getBrand());
			preparedStatement.setString(4, vehicle.getModel());
			preparedStatement.setDouble(5, vehicle.getPrice());
			preparedStatement.setString(6, vehicle.getColor());

			if (vehicle instanceof Car) {

				Car car = (Car) vehicle;

				preparedStatement.setInt(7, car.getNumberOfDoors());
				preparedStatement.setString(8, car.getTransmissionType());

				preparedStatement.setNull(9, Types.INTEGER);
				preparedStatement.setNull(10, Types.VARCHAR);

				preparedStatement.setString(11, car.getFuelType());

			} else if (vehicle instanceof Bike) {

				Bike bike = (Bike) vehicle;

				preparedStatement.setNull(7, Types.INTEGER);
				preparedStatement.setNull(8, Types.VARCHAR);

				preparedStatement.setInt(9, bike.getEngineCapacity());
				preparedStatement.setString(10, bike.getBikeType());

				preparedStatement.setString(11, bike.getFuelType());
			}

			int row = preparedStatement.executeUpdate();

			if (row > 0) {
				System.out.println("Vehicle Inserted Successfully!");
			} else {
				System.out.println("Vehicle Insertion Failed!");
			}

		} catch (SQLException e) {
			System.out.println(e);
		}finally {
		    closeConnection();
		}
	}

	@Override
	public void updateVehicle(Vehicle vehicle, int choice) {

	    openConnection();
	    if (connection == null) {
	        System.out.println("Database Connection Failed!");
	        return;
	    }

	    if (!(vehicle instanceof Car) && !(vehicle instanceof Bike)) {
	        System.out.println("Invalid Vehicle Type!");
	        return;
	    }

	    String query = null;

	    switch (choice) {

	    case 1:
	        query = "UPDATE vehicles SET brand=? WHERE vehicle_id=?";
	        break;

	    case 2:
	        query = "UPDATE vehicles SET model=? WHERE vehicle_id=?";
	        break;

	    case 3:
	        query = "UPDATE vehicles SET price=? WHERE vehicle_id=?";
	        break;

	    case 4:
	        query = "UPDATE vehicles SET color=? WHERE vehicle_id=?";
	        break;

	    case 5:
	        if (vehicle instanceof Car) {
	            query = "UPDATE vehicles SET number_of_doors=? WHERE vehicle_id=?";
	        } else {
	            query = "UPDATE vehicles SET engine_capacity=? WHERE vehicle_id=?";
	        }
	        break;

	    case 6:
	        if (vehicle instanceof Car) {
	            query = "UPDATE vehicles SET transmission_type=? WHERE vehicle_id=?";
	        } else {
	            query = "UPDATE vehicles SET bike_type=? WHERE vehicle_id=?";
	        }
	        break;

	    case 7:
	        query = "UPDATE vehicles SET fuel_type=? WHERE vehicle_id=?";
	        break;

	    default:
	        System.out.println("Invalid Choice!");
	        return;
	    }

	    try {

	        preparedStatement = connection.prepareStatement(query);

	        switch (choice) {

	        case 1:
	            preparedStatement.setString(1, vehicle.getBrand());
	            break;

	        case 2:
	            preparedStatement.setString(1, vehicle.getModel());
	            break;

	        case 3:
	            preparedStatement.setDouble(1, vehicle.getPrice());
	            break;

	        case 4:
	            preparedStatement.setString(1, vehicle.getColor());
	            break;

	        case 5:
	            if (vehicle instanceof Car) {
	                preparedStatement.setInt(1, ((Car) vehicle).getNumberOfDoors());
	            } else {
	                preparedStatement.setInt(1, ((Bike) vehicle).getEngineCapacity());
	            }
	            break;

	        case 6:
	            if (vehicle instanceof Car) {
	                preparedStatement.setString(1, ((Car) vehicle).getTransmissionType());
	            } else {
	                preparedStatement.setString(1, ((Bike) vehicle).getBikeType());
	            }
	            break;

	        case 7:
	            preparedStatement.setString(1,
	                    vehicle instanceof Car
	                    ? ((Car) vehicle).getFuelType()
	                    : ((Bike) vehicle).getFuelType());
	            break;
	        }

	        preparedStatement.setInt(2, vehicle.getVehicleId());

	        int row = preparedStatement.executeUpdate();

	        if (row > 0) {
	            System.out.println("\nVehicle Updated Successfully!");
	        } else {
	            System.out.println("\nNo Record Updated!");
	        }

	    } catch (SQLException e) {
			System.out.println(e);
		}finally {
		    closeConnection();
		}
	}

	@Override
	public void deleteVehicle(int vehicleId) {

	    openConnection();

	    if (connection == null) {
	        System.out.println("Database Connection Failed!");
	        return;
	    }

	    String query = "DELETE FROM vehicles WHERE vehicle_id=?";

	    try {

	        preparedStatement = connection.prepareStatement(query);

	        preparedStatement.setInt(1, vehicleId);

	        int row = preparedStatement.executeUpdate();

	        if (row > 0) {
	            System.out.println("\nVehicle Deleted Successfully!");
	        } else {
	            System.out.println("\nVehicle Not Found!");
	        }

	    } catch (SQLException e) {
			System.out.println(e);
		}finally {
		    closeConnection();
		}
	}
	
	@Override
	public Vehicle showVehicleById(int vehicleId) {

		openConnection();
		if (connection == null) {
			System.out.println("Database Connection Failed!\n");
			return null;
		}

		Vehicle vehicle = null;

		String query = "SELECT * FROM vehicles WHERE vehicle_id = ?";

		try {

			preparedStatement = connection.prepareStatement(query);

			preparedStatement.setInt(1, vehicleId);

			resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {

				String vehicleType = resultSet.getString("vehicle_type");

				if (vehicleType.equalsIgnoreCase("Car")) {

					Car car = new Car();

					car.setVehicleId(resultSet.getInt("vehicle_id"));
					car.setBrand(resultSet.getString("brand"));
					car.setModel(resultSet.getString("model"));
					car.setPrice(resultSet.getDouble("price"));
					car.setColor(resultSet.getString("color"));

					car.setNumberOfDoors(resultSet.getInt("number_of_doors"));
					car.setTransmissionType(resultSet.getString("transmission_type"));
					car.setFuelType(resultSet.getString("fuel_type"));

					vehicle = car;

				} else if (vehicleType.equalsIgnoreCase("Bike")) {

					Bike bike = new Bike();

					bike.setVehicleId(resultSet.getInt("vehicle_id"));
					bike.setBrand(resultSet.getString("brand"));
					bike.setModel(resultSet.getString("model"));
					bike.setPrice(resultSet.getDouble("price"));
					bike.setColor(resultSet.getString("color"));

					bike.setEngineCapacity(resultSet.getInt("engine_capacity"));
					bike.setBikeType(resultSet.getString("bike_type"));
					bike.setFuelType(resultSet.getString("fuel_type"));

					vehicle = bike;
				}

			} 
		} catch (SQLException e) {
			System.out.println(e);
		}finally {
		    closeConnection();
		}

		return vehicle;
	}
	
	@Override
	public List<Vehicle> showAllVehicles() {

		List<Vehicle> vehicleList = new ArrayList<>();
		openConnection();

		if (connection == null) {
			System.out.println("Database Connection Failed!");
			return vehicleList;
		}

		String query = "SELECT * FROM vehicles";

		try {

			preparedStatement = connection.prepareStatement(query);
			resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {

				Vehicle vehicle = null;
				String vehicleType = resultSet.getString("vehicle_type");

				if (vehicleType.equalsIgnoreCase("Car")) {

					Car car = new Car();

					car.setVehicleId(resultSet.getInt("vehicle_id"));
					car.setBrand(resultSet.getString("brand"));
					car.setModel(resultSet.getString("model"));
					car.setPrice(resultSet.getDouble("price"));
					car.setColor(resultSet.getString("color"));

					car.setNumberOfDoors(resultSet.getInt("number_of_doors"));
					car.setTransmissionType(resultSet.getString("transmission_type"));
					car.setFuelType(resultSet.getString("fuel_type"));

					vehicle = car;

				} else if (vehicleType.equalsIgnoreCase("Bike")) {

					Bike bike = new Bike();

					bike.setVehicleId(resultSet.getInt("vehicle_id"));
					bike.setBrand(resultSet.getString("brand"));
					bike.setModel(resultSet.getString("model"));
					bike.setPrice(resultSet.getDouble("price"));
					bike.setColor(resultSet.getString("color"));

					bike.setEngineCapacity(resultSet.getInt("engine_capacity"));
					bike.setBikeType(resultSet.getString("bike_type"));
					bike.setFuelType(resultSet.getString("fuel_type"));

					vehicle = bike;
				}

				if (vehicle != null) {
					vehicleList.add(vehicle);
				}
			}

		} catch (SQLException e) {
			System.out.println(e);
		}finally {
		    closeConnection();
		}
		return vehicleList;
	}
}