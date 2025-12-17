package database.tables;

import database.ComputateFamilySubv;
import database.connectToDB;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import mainClasses.ContractEdu;
import org.json.JSONObject;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author cvav
 */
public class EditContractEduTable {

    public ContractEdu jsonToContractEdu(JSONObject json) throws IOException {

        ContractEdu cad = new ContractEdu();
        cad.setSalary(json.getInt("salary"));
        cad.setStart(LocalDate.parse(json.getString("hireDate")));
        cad.setEnd(LocalDate.parse(json.getString("contractEnd")));
        return cad;
    }

    public void addContrEdu(ContractEdu user) throws SQLException, ClassNotFoundException {
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement

        //Find the id of our last entry for updating the table Permament_Employee
        int empID = 0;
        String takeid = new String("SELECT * FROM employees ORDER BY employee_id DESC LIMIT 1");
        ResultSet rs = stmt.executeQuery(takeid);

        while (rs.next()) {
            empID = rs.getInt("employee_id"); //return the id
        }

        int libSub = 0;
        String findS = new String("SELECT * FROM values_of_payments");
        rs = stmt.executeQuery(findS);
        while (rs.next()) {
            libSub = rs.getInt("library_Subv");
        }

        String hireEdu = (""
                + "INSERT INTO contr_edu"
                + " VALUES ("
                + "DEFAULT,"
                + "'" + empID + " ',"
                + " ' " + user.getSalary() + " ',"
                + " ' " + ComputateFamilySubv.familySubv(empID, user.getSalary(), con) + " ',"
                + " ' " + libSub + " ',"
                + "'" + user.getStart() + " ',"
                + " ' " + user.getEnd() + " ' "
                + ")");

        try {
            stmt.executeUpdate(hireEdu);
            System.out.println("[+] CONTRACT EDU EMPLOYEE TABLE SUCCESSFULLY UPDATED \n");
        } catch (SQLException ex) {
            System.out.println("[-] CONTRACT EDU EMPLOYEE TABLE FAILED TO UPDATED\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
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
