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
public class CreateTables extends HttpServlet {

    public void createTables() throws ClassNotFoundException {

        //Establish connection to our DB
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = null;

        //Create a Employees Table
        String createEmployees = new String(""
                + "CREATE TABLE IF NOT EXISTS employees"
                + "("
                + "employee_id int NOT NULL AUTO_INCREMENT,"
                + "PRIMARY KEY(employee_id)," // ID
                + "name varchar(30) NOT NULL," //Name of employee
                + "marital_status ENUM('Single','Married') NOT NULL," //Enum typer for marital status (Single or Married)
                + "address varchar(30) NOT NULL ," //Address of employee
                + "phone_number int NOT NULL UNIQUE," //Phone Number of employee
                + "department varchar(20) NOT NULL," //Working Department of employee
                + "bank_name varchar(20) NOT NULL," //Bank Name of employee
                + "bank_account int NOT NULL UNIQUE" //Bank Account of employee
                + ");");

        //Update DataBase for Employees Table
        try {
            stmt = con.createStatement();
            stmt.executeUpdate(createEmployees);
            System.out.println("[+] CREATED TABLE: Employees\n");//
        } catch (SQLException ex) {
            System.out.println("[-] FAILED TO CREATE TABLE: Employees\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
        }

        //Create a table for Marital Status
        String createFamily = new String(""
                + "CREATE TABLE IF NOT EXISTS family"
                + "("
                + " id int NOT NULL AUTO_INCREMENT," //ID
                + "PRIMARY KEY (id),"
                + "number_children int NOT NULL," //Number of Children
                + "number_under_age_children int NOT NULL,"//Number of Under Age Children
                + "employee_id int NOT NULL," //Employee ID References Employee_ID
                + "FOREIGN KEY (employee_id) REFERENCES employees(employee_id)"
                + ");");

        //Update DataBase for Family Table
        try {
            stmt = con.createStatement();
            stmt.executeUpdate(createFamily);
            System.out.println("[+] CREATED TABLE: Family\n");//
        } catch (SQLException ex) {
            System.out.println("[-] FAILED TO CREATE TABLE: Family\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
        }

        String paymentadminPerm = new String(""
                + "CREATE TABLE IF NOT EXISTS perm_admin"
                + "("
                + "id int NOT NULL AUTO_INCREMENT,"
                + "PRIMARY KEY(id),"
                + "employee_id int NOT NULL,"
                + "FOREIGN KEY (employee_id) REFERENCES employees (employee_id),"
                + "salary int NOT NULL,"
                + "extra_salary int NOT NULL,"
                + "family_subv int NOT NULL,"
                + "hire_date DATE NOT NULL"
                + ");");

        //Update DB for table Contract Holders Employees
        try {
            stmt = con.createStatement();
            stmt.executeUpdate(paymentadminPerm);
            System.out.println("[+] CREATED TABLE: perm admin\n");
        } catch (SQLException ex) {
            System.out.println("[-] FAILED TO CREATE TABLE: perm admin\n[!]ERROR MESSAGE:\n\t" + ex + "\n");
        }

        String adminCont = new String(""
                + "CREATE TABLE IF NOT EXISTS contr_admin"
                + "("
                + "id int NOT NULL AUTO_INCREMENT,"
                + "PRIMARY KEY(id),"
                + "employee_id int NOT NULL,"
                + "FOREIGN KEY (employee_id) REFERENCES employees (employee_id),"
                + "salary int NOT NULL,"
                + "family_subv int NOT NULL,"
                + "hire_date DATE NOT NULL,"
                + "end_contract DATE NOT NULL"
                + ");");

        try {
            stmt = con.createStatement();
            stmt.executeUpdate(adminCont);
            System.out.println("[+] CREATED TABLE: contr admin\n");
        } catch (SQLException ex) {
            System.out.println("[-] FAILED TO CREATE TABLE: contr admin\n[!]ERROR MESSAGE:\n\t" + ex + "\n");
        }

        String permEdu = new String(""
                + "CREATE TABLE IF NOT EXISTS perm_edu"
                + "("
                + "id int NOT NULL AUTO_INCREMENT,"
                + "PRIMARY KEY(id),"
                + "employee_id int NOT NULL,"
                + "FOREIGN KEY (employee_id) REFERENCES employees (employee_id),"
                + "salary int NOT NULL,"
                + "extra_salary int NOT NULL,"
                + "family_subv int NOT NULL,"
                + "research_subv int NOT NULL,"
                + "hire_date DATE NOT NULL"
                + ");");

        //Update DB for table Contract Holders Employees
        try {
            stmt = con.createStatement();
            stmt.executeUpdate(permEdu);
            System.out.println("[+] CREATED TABLE: perm_edu\n");
        } catch (SQLException ex) {
            System.out.println("[-] FAILED TO CREATE TABLE: perm_edu\n[!]ERROR MESSAGE:\n\t" + ex + "\n");
        }

        String contrEdu = new String(""
                + "CREATE TABLE IF NOT EXISTS contr_edu"
                + "("
                + "id int NOT NULL AUTO_INCREMENT,"
                + "PRIMARY KEY(id),"
                + "employee_id int NOT NULL,"
                + "FOREIGN KEY (employee_id) REFERENCES employees (employee_id),"
                + "salary int NOT NULL,"
                + "family_subv int NOT NULL,"
                + "library_subv int NOT NULL,"
                + "hire_date DATE NOT NULL,"
                + "end_contract DATE NOT NULL"
                + ");");

        try {
            stmt = con.createStatement();
            stmt.executeUpdate(contrEdu);
            System.out.println("[+] CREATED TABLE: perm_edu\n");
        } catch (SQLException ex) {
            System.out.println("[-] FAILED TO CREATE TABLE: perm_edu\n[!]ERROR MESSAGE:\n\t" + ex + "\n");
        }

        String values = new String(""
                + "CREATE TABLE IF NOT EXISTS values_of_payments"
                + "("
                + "id int NOT NULL AUTO_INCREMENT,"
                + "PRIMARY KEY(id),"
                + "salary_perm_edu int NOT NULL,"
                + "salary_perm_admin int NOT NULL,"
                + "library_subv int NOT NULL,"
                + "research_subv int NOT NULL"
                + ");");

        try {
            stmt = con.createStatement();
            stmt.executeUpdate(values);
            System.out.println("[+] CREATED TABLE: values of payments\n");
        } catch (SQLException ex) {
            System.out.println("[-] FAILED TO CREATE TABLE: values of payments\n[!]ERROR MESSAGE:\n\t" + ex + "\n");
        }

        String createStatusPayment = new String(""
                + "CREATE TABLE IF NOT EXISTS payment_status"
                + "("
                + "id int NOT NULL AUTO_INCREMENT,"
                + "PRIMARY KEY(id)," // ID
                + "employee_id int NOT NULL,"
                + "FOREIGN KEY (employee_id) REFERENCES employees (employee_id),"
                + " total_salary int NOT NULL,"
                + "last_date_paid DATE NOT NULL "
                + ");");

        //Update DataBase for Employees Table
        try {
            stmt = con.createStatement();
            stmt.executeUpdate(createStatusPayment);
            System.out.println("[+] CREATED TABLE: Status Payment\n");//
        } catch (SQLException ex) {
            System.out.println("[-] FAILED TO CREATE TABLE: Status Payment\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
        }

        //Close connection to DB
        try {
            stmt.close();
            con.close();
            System.out.println("[+] CONNECTION CLOSED\n\n\n");
        } catch (SQLException ex) {
            System.out.println("[-] CLOSE CONNECTION FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n\n\n");
        }

    }
}
