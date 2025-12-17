/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database.tables;

import database.ComputateExtraSalary;
import database.ComputateFamilySubv;
import database.connectToDB;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

/**
 *
 * @author cvav
 */
public class EditStatusSalaryTable {

    public void editStatusSalary(int id, LocalDate d) throws ClassNotFoundException, SQLException {
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement

        //Find the id of our last entry for updating the table Permament_Employee
        int salary = 0;
        int extraSalary = 0;
        int familySubv = 0;
        int subv = 0;
        int total = 0;
        String takeall = new String("SELECT * FROM contr_admin WHERE employee_id=" + id);
        ResultSet rs = stmt.executeQuery(takeall);
        System.out.println(rs);
        if (rs != null) {
            while (rs.next()) {
                salary = rs.getInt("salary");
                familySubv = rs.getInt("family_subv");
            }
            total = salary + familySubv;
        }
        takeall = new String("SELECT * FROM perm_admin WHERE employee_id=" + id);
        rs = stmt.executeQuery(takeall);
        System.out.println(rs);
        if (rs != null) {
            while (rs.next()) {
                salary = rs.getInt("salary");
                familySubv = rs.getInt("family_subv");
                extraSalary = rs.getInt("extra_salary");
            }
            total = salary + familySubv + extraSalary;
        }

        takeall = new String("SELECT * FROM contr_edu WHERE employee_id=" + id);
        rs = stmt.executeQuery(takeall);
        if (rs != null) {
            while (rs.next()) {
                salary = rs.getInt("salary");
                familySubv = rs.getInt("family_subv");
                subv = rs.getInt("library_subv");
            }
            total = salary + familySubv + subv;
        }

        takeall = new String("SELECT * FROM perm_edu WHERE employee_id=" + id);
        rs = stmt.executeQuery(takeall);
        System.out.println(rs);
        if (rs != null) {
            while (rs.next()) {
                salary = rs.getInt("salary");
                familySubv = rs.getInt("family_subv");
                subv = rs.getInt("research_subv");
                extraSalary = rs.getInt("extra_salary");
            }
            total = salary + familySubv + subv + extraSalary;
        }

        //Find family subv
        String sal = new String(""
                + "INSERT INTO payment_status"
                + " VALUES ("
                + "DEFAULT,"
                + "'" + id + " ',"
                + " ' " + total + " ' ,"
                + " ' " + d + " ' "
                + ")");

        try {
            stmt.executeUpdate(sal);
            System.out.println("[+] STATUS SALARY TABLE SUCCESSFULLY UPDATED \n");
        } catch (SQLException ex) {
            System.out.println("[-]  STATUS SALARY TABLE FAILED TO UPDATED\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
        }
        try {
            stmt.close();
            con.close();
            System.out.println("[+] CONNECTION CLOSED\n\n\n");
        } catch (SQLException ex) {
            System.out.println("[-] CLOSE CONNECTION FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n\n\n");
        }
    }

    public void editStatusSalaryAll(LocalDate d) throws ClassNotFoundException, SQLException {
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmtt = con.createStatement(); //Create Statement
        Statement stmt = con.createStatement();

        String takeallEmp = new String("SELECT employee_id FROM employees");
        ResultSet rss = stmtt.executeQuery(takeallEmp);
        while (rss.next()) {
            int id = rss.getInt("employee_id");
            //Find the id of our last entry for updating the table Permament_Employee
            int salary = 0;
            int extraSalary = 0;
            int familySubv = 0;
            int subv = 0;
            int total = 0;
            String takeall = new String("SELECT * FROM contr_admin WHERE employee_id=" + id);
            ResultSet rs = stmt.executeQuery(takeall);
            if (rs != null) {
                while (rs.next()) {
                    salary = rs.getInt("salary");
                    familySubv = rs.getInt("family_subv");
                }
                total = salary + familySubv;
            }
            takeall = new String("SELECT * FROM perm_admin WHERE employee_id=" + id);
            rs = stmt.executeQuery(takeall);
            System.out.println(rs);
            if (rs != null) {
                while (rs.next()) {
                    salary = rs.getInt("salary");
                    familySubv = rs.getInt("family_subv");
                    extraSalary = rs.getInt("extra_salary");
                }
                total = salary + familySubv + extraSalary;
            }

            takeall = new String("SELECT * FROM contr_edu WHERE employee_id=" + id);
            rs = stmt.executeQuery(takeall);
            System.out.println(rs);
            if (rs != null) {
                while (rs.next()) {
                    salary = rs.getInt("salary");
                    familySubv = rs.getInt("family_subv");
                    subv = rs.getInt("library_subv");
                }
                total = salary + familySubv + subv;
            }

            takeall = new String("SELECT * FROM perm_edu WHERE employee_id=" + id);
            rs = stmt.executeQuery(takeall);
            System.out.println(rs);
            if (rs != null) {
                while (rs.next()) {
                    salary = rs.getInt("salary");
                    familySubv = rs.getInt("family_subv");
                    subv = rs.getInt("research_subv");
                    extraSalary = rs.getInt("extra_salary");
                }
                total = salary + familySubv + subv + extraSalary;
            }

            //Find family subv
            String sal = new String(""
                    + "INSERT INTO payment_status"
                    + " VALUES ("
                    + "DEFAULT,"
                    + "'" + id + " ',"
                    + " ' " + total + " ' ,"
                    + " ' " + d + " ' "
                    + ")");

            try {
                stmt.executeUpdate(sal);
                System.out.println("[+] STATUS SALARY TABLE SUCCESSFULLY UPDATED \n");
            } catch (SQLException ex) {
                System.out.println("[-]  STATUS SALARY TABLE FAILED TO UPDATED\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
            }

        }
        try {
            stmt.close();
            stmtt.close();
            con.close();
            System.out.println("[+] CONNECTION CLOSED\n\n\n");
        } catch (SQLException ex) {
            System.out.println("[-] CLOSE CONNECTION FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n\n\n");
        }
    }

}
