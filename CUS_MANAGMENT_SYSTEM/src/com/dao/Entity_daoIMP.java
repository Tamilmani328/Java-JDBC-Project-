package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.dto.Entity;
import com.dto.Entity_car;
import com.util.DBConnection;

// ===================================================== customer details =============================================================
public class Entity_daoIMP implements Entity_dao {
	Connection con = null;

	@Override
	public List getEntity() {

		ArrayList<Entity> e = new ArrayList<Entity>();

		Statement statement = null;
		ResultSet res = null;
		con = DBConnection.getConnection();

		String q = "select * from customer";

		try {
			statement = con.createStatement();

			res = statement.executeQuery(q);

			while (res.next()) {
				int cus_id = res.getInt(1);
				String cus_name = res.getString(2);
				long cus_number = res.getLong(3);
				String cus_gen = res.getString(4);

				Entity employee = new Entity(cus_id, cus_name, cus_number, cus_gen);
				e.add(employee);
			}

		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} finally {
			try {
				res.close();
				statement.close();
			} catch (SQLException eee) {
				// TODO Auto-generated catch block
				eee.printStackTrace();
			}
		}

		return e;
	}

	@Override
	public Entity getEntity(int cus_id) {

		PreparedStatement pstmt = null;
		ResultSet res = null;
		con = DBConnection.getConnection();
		String q = "select * from customer where cus_id=?";
		try {
			pstmt = con.prepareStatement(q);

			pstmt.setInt(1, cus_id);

			res = pstmt.executeQuery();

			if (res.next()) {
				int cus_id1 = res.getInt(1);
				String cus_name = res.getString(2);
				long cus_number = res.getLong(3);
				String cus_gen = res.getString(4);

				Entity e = new Entity(cus_id1, cus_name, cus_number, cus_gen);
				return e;

			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public boolean insertEntity(int cus_id, String cus_name, long cus_number, String cus_gen) {

		PreparedStatement pstmt = null;

		con = DBConnection.getConnection();
		String q1 = "insert into customer (cus_id,cus_name,cus_number,cus_gen) values(?,?,?,?)";
		try {
			pstmt = con.prepareStatement(q1);

			pstmt.setInt(1, cus_id);
			pstmt.setString(2, cus_name);
			pstmt.setLong(3, cus_number);
			pstmt.setString(4, cus_gen);

			pstmt.executeUpdate();
			return true;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	@Override
	public int updateEntity(int cus_id, long cus_number) {

		PreparedStatement pstmt = null;
		con = DBConnection.getConnection();
		int res = 0;
		String q = "update customer set cus_number=? where cus_id=? ";

		try {
			pstmt = con.prepareStatement(q);

			pstmt.setLong(1, cus_number);
			pstmt.setInt(2, cus_id);
			res = pstmt.executeUpdate();

		} catch (SQLException e) {

			e.printStackTrace();
		}
		return res;
	}

	@Override
	public boolean updateEntity(int cus_id, String cus_name) {

		PreparedStatement pstmt = null;
		con = DBConnection.getConnection();

		String q = "update customer set cus_name=? where cus_id=? ";

		try {
			pstmt = con.prepareStatement(q);

			pstmt.setString(1, cus_name);
			pstmt.setInt(2, cus_id);

			pstmt.executeUpdate();

			return true;

		} catch (SQLException e) {

			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteEntity(int cus_id) {

		int res = 0;
		con = DBConnection.getConnection();
		PreparedStatement pstmt = null;

		String q = "delete from customer where cus_id=?";

		try {
			pstmt = con.prepareStatement(q);
			pstmt.setInt(1, cus_id);
			res = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				pstmt.close();
			} catch (Exception e2) {
				// TODO: handle exception
				e2.printStackTrace();
			}
		}
		return res > 0;

	}

	public boolean deleteEntity() {
		con = DBConnection.getConnection();
		Statement stmt = null;

		String q = "delete from customer";

		try {
			stmt = con.createStatement();

			stmt.executeUpdate(q);
			return true;

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				stmt.close();
			} catch (Exception e2) {

				e2.printStackTrace();
			}
		}
		return false;

	}

	public int count() {

		con = DBConnection.getConnection();
		Statement stmt = null;

		int count = 0;
		ResultSet res = null;
		String q = "select * from customer";

		try {
			stmt = con.createStatement();

			res = stmt.executeQuery(q);
			while (res.next()) {
				count++;
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				stmt.close();
			} catch (Exception e2) {

				e2.printStackTrace();
			}
		}
		return count;

	}

//===================================================== car details =============================================================
	@Override
	public List getEntity_car() {
		// TODO Auto-generated method stub
		ArrayList<Entity_car> e = new ArrayList<Entity_car>();

		Statement statement = null;
		ResultSet res = null;
		con = DBConnection.getConnection();

		String q = "select * from car";

		try {
			statement = con.createStatement();

			res = statement.executeQuery(q);

			while (res.next()) {
				int car_id = res.getInt(1);
				String car_name = res.getString(2);
				int car_model = res.getInt(3);
				int car_price = res.getInt(4);
				int cus_id = res.getInt(5);

				Entity_car employee = new Entity_car(car_id, car_name, car_model, car_price, cus_id);
				e.add(employee);
			}

		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} finally {
			try {
				res.close();
				statement.close();
			} catch (SQLException eee) {
				// TODO Auto-generated catch block
				eee.printStackTrace();
			}
		}

		return e;
	}

	@Override
	public Entity_car getEntity_car(int car_id) {
		// TODO Auto-generated method stub

		PreparedStatement pstmt = null;
		ResultSet res = null;
		con = DBConnection.getConnection();
		String q = "select * from car where car_id=?";
		try {
			pstmt = con.prepareStatement(q);

			pstmt.setInt(1, car_id);

			res = pstmt.executeQuery();

			if (res.next()) {
				int car_id1 = res.getInt(1);
				String car_name = res.getString(2);
				int car_model = res.getInt(3);
				int car_price = res.getInt(4);
				int cus_id = res.getInt(5);

				Entity_car e = new Entity_car(car_id1, car_name, car_model, car_price, cus_id);
				return e;

			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public boolean insertEntity_car(int car_id, String car_name, int car_model, int car_price, int cus_id) {
		// TODO Auto-generated method stub
		PreparedStatement pstmt = null;

		con = DBConnection.getConnection();
		String q1 = "insert into car (car_id,car_name,car_model,car_price,cus_id) values(?,?,?,?,?)";
		try {
			pstmt = con.prepareStatement(q1);

			pstmt.setInt(1, car_id);
			pstmt.setString(2, car_name);
			pstmt.setInt(3, car_model);
			pstmt.setInt(4, car_price);
			pstmt.setInt(5, cus_id);

			pstmt.executeUpdate();
			return true;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;

	}

	@Override
	public int updateEntity_car(int car_id, int car_price) {
		// TODO Auto-generated method stub
		PreparedStatement pstmt = null;
		con = DBConnection.getConnection();
		int res = 0;
		String q = "update car set car_price=? where car_id=? ";

		try {
			pstmt = con.prepareStatement(q);

			pstmt.setLong(1, car_price);
			pstmt.setInt(2, car_id);
			res = pstmt.executeUpdate();

		} catch (SQLException e) {

			e.printStackTrace();
		}
		return res;
	}

	@Override
	public boolean deleteEntity_car(int car_id) {
		// TODO Auto-generated method stub

		int res = 0;
		con = DBConnection.getConnection();
		PreparedStatement pstmt = null;

		String q = "delete from car where car_id=?";

		try {
			pstmt = con.prepareStatement(q);
			pstmt.setInt(1, car_id);
			res = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				pstmt.close();
			} catch (Exception e2) {
				// TODO: handle exception
				e2.printStackTrace();
			}
		}
		return res > 0;
	}

	@Override
	public boolean deleteEntity_car() {
		// TODO Auto-generated method stub
		con = DBConnection.getConnection();
		Statement stmt = null;

		String q = "delete from car";

		try {
			stmt = con.createStatement();

			stmt.executeUpdate(q);
			return true;

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				stmt.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return false;

	}

	@Override
	public void combineTable(int id) {
		// TODO Auto-generated method stub
		PreparedStatement pstmt = null;
//	PreparedStatement pstmt1=null;
		ResultSet res = null;
		Connection con = null;
		try {

			// ========== Customer Details ==================
			con = DBConnection.getConnection();
			String q = " SELECT * FROM customer WHERE cus_id = ?";
			pstmt = con.prepareStatement(q);
			pstmt.setInt(1, id);

			res = pstmt.executeQuery();

			if (res.next()) {

				System.out.println("===== CUSTOMER DETAILS =====");
				System.out.println("Cus_ID   : " + res.getInt(1));
				System.out.println("Name     : " + res.getString(2));
				System.out.println("Number   : " + res.getLong(3));
				System.out.println("Gender   : " + res.getString(4));

				// Car Details
				String q1 = "SELECT * FROM car WHERE cus_id = ?";
				pstmt = con.prepareStatement(q1);
				pstmt.setInt(1, id);

				res = pstmt.executeQuery();

				if (res.next()) {

					System.out.println("===== CAR DETAILS =====");
					System.out.println("Car ID     : " + res.getInt(1));
					System.out.println("Car Name   : " + res.getString(2));
					System.out.println("Car Model  : " + res.getInt(3));
					System.out.println("Car Price  : " + res.getDouble(4));

				} else {
					System.out.println("No Car Found.");
				}

			} else {
				System.out.println("Customer Not Found.");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
