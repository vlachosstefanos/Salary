/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.http.HttpServlet;

/**
 *
 * @author asklj
 */
public class DeleteTables extends HttpServlet {

	public void deleteTables() throws ClassNotFoundException {

		//Establish Connection with DB
		Connection con = connectToDB.connect();
		Statement stmt = null;

		String deleteEmployeesTable = new String(""
                    + "DROP TABLE family, contr_admin, contr_edu, perm_admin, perm_edu, payment_status, employees,values_of_payments;");                //Delete All Tables

		//Update DB for deleting Employee Table
		try {
			stmt = con.createStatement();
			stmt.execute(deleteEmployeesTable);
			System.out.println("[+] DELETED ALL TABLES\n");
		} catch (SQLException ex) {
			System.out.println("[-] FAILED TO DELETE ALL TABLES\n[!]ERROR MESSAGE:\n\t" + ex + "'\n");
		}

		//Close connection to DB
		try {
			con.close();
			stmt.close();
			System.out.println("[+] CONNECTION CLOSED\n\n\n");
		} catch (SQLException ex) {
			System.out.println("[-] FAILED TO CLOSE CONNECTION\n[!]ERROR MESSAGE:\n\t" + ex + "'\n\n\n");
		}

	}
}
