/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database.tables;

import database.ComputateExtraSalary;
import database.ComputateFamilySubv;
import database.connectToDB;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import mainClasses.PermEdu;
import org.json.JSONObject;

/**
 *
 * @author christos
 */
public class EditPermEduTable {

    public PermEdu jsonToPermEdu(JSONObject json) throws IOException {

        PermEdu cad = new PermEdu();
        cad.setStart(LocalDate.parse(json.getString("hireDate")));
        return cad;
    }

    public void addPermEdu(PermEdu user) throws SQLException, ClassNotFoundException {
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement

        //Find the id of our last entry for updating the table Permament_Employee
        int empID = 0;
        String takeid = new String("SELECT * FROM employees ORDER BY employee_id DESC LIMIT 1");
        ResultSet rs = stmt.executeQuery(takeid);

        while (rs.next()) {
            empID = rs.getInt("employee_id"); //return the id
        }


        //Find salary and reSearch subv
        int sal = 0;
        int reSub = 0;
        String findSalary = new String("SELECT * FROM values_of_payments");
        rs = stmt.executeQuery(findSalary);
        while (rs.next()) {
            sal = rs.getInt("salary_perm_edu");
            reSub = rs.getInt("research_Subv");
        }
        //Find family subv
        String hireEdu = (""
                + "INSERT INTO perm_edu"
                + " VALUES ("
                + "DEFAULT,"
                + "'" + empID + " ',"
                + " ' " + sal + " ',"
                + " ' " + ComputateExtraSalary.extraSal(user.getStart(), sal) + " ' ,"
                + " ' " + ComputateFamilySubv.familySubv(empID, sal, con) + " ',"
                + " ' " + reSub + " ',"
                + "'" + user.getStart() + " '"
                + ")");

        try {
            stmt.executeUpdate(hireEdu);
            System.out.println("[+] PERM EDU EMPLOYEE TABLE SUCCESSFULLY UPDATED \n");
        } catch (SQLException ex) {
            System.out.println("[-] PERM EDU EMPLOYEE TABLE FAILED TO UPDATED\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
        }
        try {
            stmt.close();
            con.close();
            System.out.println("[+] CONNECTION CLOSED\n\n\n");
        } catch (SQLException ex) {
            System.out.println("[-] CLOSE CONNECTION FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n\n\n");
        }
    }
}
