/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package test.salaryuoc;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import database.connectToDB;

import java.sql.Connection;
import java.sql.Statement;


/**
 *
 * @author vlach
 */
public class HireEmployee {
    //Insert to Table Employees
    public static void addEmployee(String Name, String Marital_Status, String Address, int Phone_Number, String Department, LocalDate Date, String Bank_Name, int Bank_Account, int mtypeemp, int mcategory, LocalDate Date1, LocalDate Date2)            throws SQLException, ClassNotFoundException {
        
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement

        String createEmployee = new String(" "
                + "INSERT INTO employees"
                + " VALUES ("
                + "DEFAULT,"
                + "'" + Name + "',"
                + "'" + Marital_Status + "',"
                + "'" + Address + "',"
                + "'" + Phone_Number + "',"
                + "'" + Department + "',"
                + "'" + Date + "',"
                + "'" + Bank_Name + "',"
                + "'" + Bank_Account + "'"
                + ")"
        );
        
        try{
        stmt.executeUpdate(createEmployee);
        System.out.println("[+] EMPLOYEE CREATED SUCCESSFULLY. NAME OF EMPLOYEE: "+Name+" \n");
        }
        catch (SQLException ex) {
            System.out.println("[-] INSERT EMPLOYEE FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
        }

        try {
            stmt.close();
            con.close();
            System.out.println("[+] CONNECTION CLOSED\n\n\n");
        } catch (SQLException ex) {
            System.out.println("[-] CLOSE CONNECTION FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n\n\n");
        }

    }

    public static void addPermAdmin(LocalDate hiredate,int salary,int family_subv) throws SQLException, ClassNotFoundException {
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement
    
        
        //Find the id of our last entry for updating the table Permament_Employee
        int empID = 0;
        String takeid = new String("SELECT * FROM employees ORDER BY employee_id DESC LIMIT 1");

        ResultSet rs = stmt.executeQuery(takeid);

        
        
        while (rs.next()) {
            empID = rs.getInt("employee_id"); //return the id 
        }

        String hirePermament = (""
                + "INSERT INTO perm_admin"
                + " VALUES ("
                + "DEFAULT,"
                + "'" + empID + " ',"
                + " ' " +salary+" ',"
                + " ' " + family_subv + " ', "
                + "'" + hiredate+ " ')");

        try{
        stmt.executeUpdate(hirePermament);
        System.out.println("[+] PERMAMENT ADMIN EMPLOYEE TABLE SUCCESSFULLY UPDATED \n");
        }
        catch (SQLException ex) {
            System.out.println("[-] PERMAMENT ADMIN EMPLOYEE TABLE FAILED TO UPDATED\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
        }
       
    }

       public static void addPermEdu(LocalDate hiredate,int salary,int family_subv,int research_subv) throws SQLException, ClassNotFoundException {
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement
    
        
        //Find the id of our last entry for updating the table Permament_Employee
        int empID = 0;
        String takeid = new String("SELECT * FROM employees ORDER BY employee_id DESC LIMIT 1");

        ResultSet rs = stmt.executeQuery(takeid);

        
        
        while (rs.next()) {
            empID = rs.getInt("employee_id"); //return the id 
        }

        String hirePermament = (""
                + "INSERT INTO perm_edu"
                + " VALUES ("
                + "DEFAULT,"
                + "'" + empID + " ',"
                + " ' " +salary+" ',"
                + " ' " + family_subv + " ',"
                + " ' " + research_subv + " ',"
                + "'" + hiredate+ " ')");

        try{
        stmt.executeUpdate(hirePermament);
        System.out.println("[+] PERMAMENT EDU EMPLOYEE TABLE SUCCESSFULLY UPDATED \n");
        }
        catch (SQLException ex) {
            System.out.println("[-] PERMAMENT EDU EMPLOYEE TABLE FAILED TO UPDATED\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
        }
       
    }

    public static void addContrEdu(LocalDate hiredate,LocalDate end,int salary,int family_subv,int library_subv) throws SQLException, ClassNotFoundException {
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement
    
        
        //Find the id of our last entry for updating the table Permament_Employee
        int empID = 0;
        String takeid = new String("SELECT * FROM employees ORDER BY employee_id DESC LIMIT 1");

        ResultSet rs = stmt.executeQuery(takeid);

        
        
        while (rs.next()) {
            empID = rs.getInt("employee_id"); //return the id 
        }

        String hireEdu = (""
                + "INSERT INTO contr_edu"
                + " VALUES ("
                + "DEFAULT,"
                + "'" + empID + " ',"
                + " ' " +salary+" ',"
                + " ' " + family_subv + " ',"
                + " ' " + library_subv + " ',"
                + "'" + hiredate+ " ',"
                + " ' " + end+" ' "
                + ")");

        try{
        stmt.executeUpdate(hireEdu);
        System.out.println("[+] CONTRACT EDU EMPLOYEE TABLE SUCCESSFULLY UPDATED \n");
        }
        catch (SQLException ex) {
            System.out.println("[-] CONTRACT EDU EMPLOYEE TABLE FAILED TO UPDATED\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
        }
       
    }
    
    
       
       
}
