package com.dto;

public class Entity_car {

	private int car_id;
	private String car_name;
	private int car_model;
	private int car_price;
	private int cus_id;
	
	public Entity_car(int car_id, String car_name, int car_model, int car_price, int cus_id) {
		super();
		this.car_id = car_id;
		this.car_name = car_name;
		this.car_model = car_model;
		this.car_price = car_price;
		this.cus_id=cus_id;
		
	}
	public Entity_car() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getCar_id() {
		return car_id;
	}
	public void setCar_id(int car_id) {
		this.car_id = car_id;
	}
	public String getCar_name() {
		return car_name;
	}
	public void setCar_name(String car_name) {
		this.car_name = car_name;
	}
	public int getCar_model() {
		return car_model;
	}
	public void setCar_model(int car_model) {
		this.car_model = car_model;
	}
	public int getCar_price() {
		return car_price;
	}
	public void setCar_price(int car_price) {
		this.car_price = car_price;
	}
	public int getCus_id() {
		return cus_id;
	}
	public void setCus_id(int cus_id) {
		this.cus_id=cus_id;
	}
	
	
}
