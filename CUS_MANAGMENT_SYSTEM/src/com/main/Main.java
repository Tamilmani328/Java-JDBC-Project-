package com.main;

import java.util.List;
import java.util.Scanner;

import com.dao.Entity_daoIMP;
import com.dto.Entity;
import com.dto.Entity_car;

public class Main {
	public static void main(String[] args) {

		Entity e = new Entity();

		Entity_car ee = new Entity_car();

		Entity_daoIMP ed = new Entity_daoIMP();

		Scanner sc = new Scanner(System.in);

		boolean r = true;

		while (r) {
			
			
			System.out.println("  !!!!!!!!!!!!!!!!!!!!  WELCOME  !!!!!!!!!!!!!!!!!!!!!!!!!  ");
			System.out.println("  1:    === CUS INSERT DATA ===  ");
			System.out.println("  2:    === CUS UPDATE DATA ===  ");
			System.out.println("  3:    === CUS DELETE DATA ===  ");
			System.out.println("  4:    === CUS LIST DATA =====  ");
			System.out.println("  5:    === CUS READ DATA =====  ");
			System.out.println("  6:    === CUS COUNT DATA ====  ");
			System.out.println(" ======================================= ");
			System.out.println("  7:    === CAR INSERT DATA ===  ");
			System.out.println("  8:    === CAR UPDATE DATA ===  ");
			System.out.println("  9:    === CAR DELETE DATA ===  ");
			System.out.println("  10:   === CAR LIST DATA ===== ");
			System.out.println("  11:   === CAR READ DATA =====  ");
			System.out.println("  12:   === CUS READ & CAR READ DATA ===  ");
			System.out.println("  13:   === EXIT ===  ");

			System.out.println("********************************************");
			System.out.println("  Enter your choice");

			int choice = sc.nextInt();
			switch (choice) {
			// ============================ insertion =============================
			case 1: {

				System.out.println("enter your cus_id");
				int id = sc.nextInt();
				e.setCus_id(id);

				System.out.println("enter your cus_name");
				String name = sc.next();
				e.setCus_name(name);

				System.out.println("enter your cus_number");
				long num = sc.nextLong();
				e.setCus_number(num);

				System.out.println("enter your cus_gen");
				String gen = sc.next();
				e.setCus_gen(gen);

				boolean res = ed.insertEntity(e.getCus_id(), e.getCus_name(), e.getCus_number(), e.getCus_gen());

				if (res) {
					System.out.println("done");
				} else {
					System.out.println("not done");
				}

				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			}
				break;

//-------------------------------------------------------------------------------------------------------------------------------------------------------

			case 2: {
				boolean r1 = true;
				while (r1) {
					System.out.println("    => 1:customer number ");
					System.out.println("    => 2:customer name ");
					System.out.println("Enter your c");
					int c = sc.nextInt();

					switch (c) {
					case 1: {
						// ===================== update cus_num id =====================
						System.out.println("enter your id");
						int id2 = sc.nextInt();
						e.setCus_id(id2);

						
						System.out.println("enter your update cus_number");
						long cus_num = sc.nextLong();
						e.setCus_number(cus_num);

						int res2 = (ed.updateEntity(e.getCus_id(), e.getCus_number()));

						if (res2 == 1) {
							System.out.println("done");
						} else {
							System.out.println("not  done");
						}

					}
						break;

					case 2: {
						// ============================== update name==============================
						System.out.println("enter your id");
						int id3 = sc.nextInt();
						e.setCus_id(id3);

						System.out.println("enter your update name");
						String name1 = sc.next();
						e.setCus_name(name1);

						boolean res1 = (ed.updateEntity(e.getCus_id(), e.getCus_name()));

						if (res1) {
							System.out.println("done");
						} else {
							System.out.println("not done");
						}
					}
						break;
					case 3: {
						r1 = false;

						System.out.println(" case 2:Exit");
					}
						break;

					default: {
						System.out.println("Invalid  Please Enter Correct Number 1 or 2 :");
						// throw new Exception("Invalid choice! Please enter 1 or 2 .");
					}
					}

				}
				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			}
				break;

//-------------------------------------------------------------------------------------------------------------------------------------------------------		  
			// ====================== delete a row =====================
			case 3: {
				boolean r2 = true;
				while (r2) {
					System.out.println("     => 1:DELETE ONE ROW   ");
					System.out.println("     => 2:DELETE WHOLE TABLE  ");

					System.out.println("enter your c1: ");
					int c1 = sc.nextInt();

					switch (c1) {
					case 1: {
						System.out.println("enter your id");
						int id1 = sc.nextInt();
						e.setCus_id(id1);

						boolean res3 = (ed.deleteEntity(e.getCus_id()));
						if (res3) {
							System.out.println("done ");
						} else {
							System.out.println("not done ");
						}
					}
						break;
					// ====================== delete whole table =====================
					case 2: {
						System.out.println(" delete:  " + ed.deleteEntity());
					}
						break;
					case 3: {
						r2 = false;
						System.out.println(" case 3:Exit");
					}
						break;

					default: {
						System.out.println("invalid");

					}
					}
				}
				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			}
				break;
//-------------------------------------------------------------------------------------------------------------------------------------------------------

			// ======================== list entire data ===================
			case 4: {
				List employee1 = ed.getEntity();

				for (Object a : employee1) {

					Entity emp = (Entity) a;

					System.out.println(emp.getCus_id() + " " + emp.getCus_name() + " " + emp.getCus_number() + " "
							+ emp.getCus_gen());

				}
				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");

			}
				break;
//--------------------------------------------------------------------------------------------------------------------------------------------------------		
			// ========================= read one row ==========================
			case 5: {

				System.out.println("enter your id");
				int id3 = sc.nextInt();
				e.setCus_id(id3);
				Entity a = ed.getEntity(id3);

				System.out.println(
						a.getCus_id() + " " + a.getCus_name() + " " + a.getCus_number() + " " + a.getCus_gen());

				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			}
				break;

//--------------------------------------------------------------------------------------------------------------------------------------------------------		
			// ========================== count DATA===========================
			case 6: {
				System.out.println("count is: " + ed.count());
				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			}
				break;
//--------------------------------------------------------------------------------------------------------------------------------------------------------		
			// =========================== CAR INSERT DATA ==========================
			case 7: {
				System.out.println("enter your car_id");
				int id = sc.nextInt();
				ee.setCar_id(id);

				System.out.println("enter your car_name");
				String name = sc.next();
				ee.setCar_name(name);

				System.out.println("enter your car_model");
				int num = sc.nextInt();
				ee.setCar_model(num);

				System.out.println("enter your car_price");
				int car_price = sc.nextInt();
				ee.setCar_price(car_price);

				System.out.println("enter your cus_id");
				int cus_id = sc.nextInt();
				ee.setCus_id(cus_id);

				boolean res = ed.insertEntity_car(ee.getCar_id(), ee.getCar_name(), ee.getCar_model(),
						ee.getCar_price(), ee.getCus_id());

				if (res) {
					System.out.println("done");
				} else {
					System.out.println("not done");
				}

				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			}
				break;
//------------------------------------------------------------------------------------------------------------------------------------------------------------		
			// ============================ CAR UPDATE DATA ============================
			case 8: {
				System.out.println("enter your id");
				int id2 = sc.nextInt();
				ee.setCar_id(id2);

				System.out.println("enter your update car_price");
				int car_price = sc.nextInt();
				ee.setCar_price(car_price);

				int res2 = (ed.updateEntity_car(ee.getCar_id(), ee.getCar_price()));

				if (res2 == 1) {
					System.out.println("done");
				} else {
					System.out.println("not  done");
				}
				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			}
				break;

//------------------------------------------------------------------------------------------------------------------------------------------------------------		
			// ============================== CAR DELETE DATA ========================================
			case 9: {
				boolean r2 = true;
				while (r2) {
					System.out.println("     => 1:DELETE ONE ROW   ");
					System.out.println("     => 2:DELETE WHOLE TABLE  ");

					System.out.println("enter your c1: ");
					int c1 = sc.nextInt();

					switch (c1) {
					case 1: {
						System.out.println("enter your id");
						int id1 = sc.nextInt();
						ee.setCar_id(id1);

						boolean res3 = (ed.deleteEntity_car(ee.getCar_id()));
						if (res3) {
							System.out.println("done ");
						} else {
							System.out.println("not done ");
						}
					}
						break;
					// ====================== delete whole table =====================
					case 2: {
						System.out.println(" delete:  " + ed.deleteEntity_car());
					}
						break;

					default: {
						System.out.println("invalid");
						r2 = false;
					}
					}
				}
				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			}
				break;

			// ------------------------------------------------------------------------------------------------------------------------------------------------------------
			// ======================================= CAR LIST ====================================
			case 10: {
				List employee1 = ed.getEntity_car();

				for (Object a : employee1) {

					Entity_car emp = (Entity_car) a;

					System.out.println(emp.getCar_id() + " " + emp.getCar_name() + " " + emp.getCar_model() + " "
							+ emp.getCar_price() + " " + emp.getCus_id());

				}
				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			}
				break;

//------------------------------------------------------------------------------------------------------------------------------------------------------------		
			// ========================= CAR READ DATA ====================
			case 11: {

				System.out.println("enter your id");
				int id3 = sc.nextInt();
				ee.setCar_id(id3);
				Entity_car ee1 = ed.getEntity_car(id3);

				System.out.println(ee1.getCar_id() + " " + ee1.getCar_name() + " " + ee1.getCar_model() + " "
						+ ee1.getCar_price() + " " + ee1.getCus_id());

				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			}
				break;

//------------------------------------------------------------------------------------------------------------------------------------------------------------	
			// ================================== CUS READ & CAR READ DATA
			// =================================
			case 12: {

				System.out.print("Enter Customer ID : ");
				int id = sc.nextInt();

				ed.combineTable(id);

				System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
			}
				break;
//------------------------------------------------------------------------------------------------------------------------------------------------------------	

			case 13: {
				System.out.println("~~~ EXIT ~~~");
				r = false;
			}
				break;
//------------------------------------------------------------------------------------------------------------------------------------------------------------		

			default: {
				System.out.println("invalid");
			}

			} // switch

		} // while

	} // main method
}
