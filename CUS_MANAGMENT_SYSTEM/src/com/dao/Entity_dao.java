package com.dao;


import java.util.List;

import com.dto.Entity;
import com.dto.Entity_car;

public interface Entity_dao {
	
	// customer details 
	
	List getEntity();
	
	Entity getEntity(int cus_id );
	
	boolean insertEntity(int cus_id,String cus_name,long cus_number,String cus_gen);
	
	boolean updateEntity(int cus_id,String cus_name);
	
	int updateEntity(int cus_id,long cus_number);

	boolean deleteEntity(int cus_id);
	
	boolean deleteEntity();
	
	int count();
	
	// car details
	
	List getEntity_car();
	
	Entity_car getEntity_car(int car_id);
	 
	boolean insertEntity_car(int car_id,String car_name,int car_model,int car_price ,int cus_id);
	
	int  updateEntity_car(int car_id,int car_price );
	
	boolean deleteEntity_car(int car_id);
	
	boolean deleteEntity_car();
	
	// ================ combine Table ==========================
	void combineTable(int id);
	}

