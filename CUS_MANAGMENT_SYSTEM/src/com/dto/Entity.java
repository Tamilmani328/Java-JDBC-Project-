package com.dto;

public class Entity {

	private int cus_id;
	private String cus_name;
	private long cus_number;
	private String cus_gen;


	public Entity(int cus_id, String cus_name, long cus_number, String cus_gen) {
		super();
		this.cus_id = cus_id;
		this.cus_name = cus_name;
		this.cus_number = cus_number;
		this.cus_gen = cus_gen;
	
	}

	public Entity() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getCus_id() {
		return cus_id;
	}

	public void setCus_id(int cus_id) {
		this.cus_id = cus_id;
	}

	public String getCus_name() {
		return cus_name;
	}

	public void setCus_name(String cus_name) {
		this.cus_name = cus_name;
	}

	public long getCus_number() {
		return cus_number;
	}

	public void setCus_number(long cus_number) {
		this.cus_number = cus_number;
	}

	public String getCus_gen() {
		return cus_gen;
	}

	public void setCus_gen(String cus_gen) {
		this.cus_gen = cus_gen;
	}                            




	
}
