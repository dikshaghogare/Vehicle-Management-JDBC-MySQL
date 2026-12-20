package com.jdbc.vehicle.pojo;

import lombok.Data;

@Data
public class Car extends Vehicle{

	private int numberOfDoors;
	private String fuelType;
	private String transmissionType;

}
