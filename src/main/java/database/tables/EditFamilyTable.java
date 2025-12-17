/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database.tables;

import database.connectToDB;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author cvav
 */
public class EditFamilyTable {

	public static void family(int kids, int underAge) throws SQLException, ClassNotFoundException {

		Connection con = connectToDB.connect(); //Connecto to DB
		Statement stmt = con.createStatement();

		//Find the id of our last entry for updating the table Permament_Employee
		int empID = 0;
		String name = null;
		String takeid = new String("SELECT * FROM employees ORDER BY employee_id DESC LIMIT 1");

		ResultSet rs = stmt.executeQuery(takeid);

		while (rs.next()) {
			empID = rs.getInt("employee_id"); //return the id 
			name = rs.getString("name"); //return the name of employee
		}

		//check if underAgekid are more than all the kids. DONT ABUSE OUR SUBVENTIONS POLICIES
		if (underAge > kids) {
			System.out.println("[-] FAMILY TABLE FAILED TO UPDATED FOR EMPLOYEE WITH NAME: " + name + "\n[!] ERROR MESSAGE: Minors are more than children\n");
			return;
		}

		String createfamily = new String(""
			+ "INSERT INTO family "
			+ "VALUES("
			+ " DEFAULT,"
			+ " ' " + kids + " ' ,"
			+ " ' " + underAge + " ' ,"
			+ " ' " + empID + " ' "
			+ ")");

		try {
			System.out.println(" ---------------------------------------------------------------------------->" + empID);
			stmt.executeUpdate(createfamily);
			System.out.println("[+] FAMILY TABLE SUCCESSFULLY UPDATED FOR EMPLOYEE WITH NAME: " + name + "\n");
		} catch (SQLException ex) {
			System.out.println("[-] FAMILY TABLE FAILED TO UPDATED FOR EMPLOYEE WITH NAME: " + name + "\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
		}

		//Close connection
		try {
			stmt.close();
			con.close();
			System.out.println("[+] CONNECTION CLOSED\n\n\n");
		} catch (SQLException ex) {
			System.out.println("[-] CLOSE CONNECTION FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n\n\n");
		}

	}

	public static void updatefamily(int kids, int underAge, int id) throws SQLException, ClassNotFoundException {

		Connection con = connectToDB.connect(); //Connecto to DB
		Statement stmt = con.createStatement();

		String name = null;
		String takename = new String("SELECT * FROM employees WHERE employee_id");

		ResultSet rs = stmt.executeQuery(takename);

		while (rs.next()) {
			name = rs.getString("name"); //return the name of employee
		}

		//check if underAgekid are more than all the kids. DONT ABUSE OUR SUBVENTIONS POLICIES
		if (underAge > kids) {
			System.out.println("[-] FAMILY TABLE FAILED TO UPDATED FOR EMPLOYEE WITH NAME: " + name + "\n[!] ERROR MESSAGE: Minors are more than children\n");
			return;
		}

		String createfamily = new String(""
			+ "INSERT INTO family "
			+ "VALUES("
			+ " DEFAULT,"
			+ " ' " + kids + " ' ,"
			+ " ' " + underAge + " ' ,"
			+ " ' " + id + " ' "
			+ ")");

		try {
                    stmt.executeUpdate(createfamily);
			System.out.println("[+] FAMILY TABLE SUCCESSFULLY UPDATED FOR EMPLOYEE WITH NAME: " + name + "\n");
		} catch (SQLException ex) {
			System.out.println("[-] FAMILY TABLE FAILED TO UPDATED FOR EMPLOYEE WITH NAME: " + name + "\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
		}

		//Close connection
		try {
			stmt.close();
			con.close();
			System.out.println("[+] CONNECTION CLOSED\n\n\n");
		} catch (SQLException ex) {
			System.out.println("[-] CLOSE CONNECTION FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n\n\n");
		}
	}

	public void updateChildren(int id, int children, int under) throws SQLException, ClassNotFoundException {
		Connection con = connectToDB.connect(); //Call function connect from connectToDB
		Statement stmt = con.createStatement(); //Create Statement
		String query = "UPDATE family SET number_children = " + children + " AND number_under_age_children = " + under + " WHERE employee_id = '" + id + "'";
		System.out.println(query);
		stmt.executeUpdate(query);

	}
}
