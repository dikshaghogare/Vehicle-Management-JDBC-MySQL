package com.jdbc.vehicle.pojo;

import lombok.Data;

@Data
public class Bike extends Vehicle{

	private int engineCapacity;
	private String bikeType;
	private String fuelType;

}
