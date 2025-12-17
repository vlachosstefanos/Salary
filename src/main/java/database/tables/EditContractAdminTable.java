/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database.tables;

import database.ComputateFamilySubv;
import database.connectToDB;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import javax.servlet.http.HttpServlet;
import mainClasses.ContractAdmin;
import org.json.JSONObject;

/**
 *
 * @author asklj
 */
public class EditContractAdminTable extends HttpServlet {

    public ContractAdmin jsonToContractAdmin(JSONObject json) throws IOException {

        ContractAdmin cad = new ContractAdmin();
        cad.setSalary(json.getInt("salary"));
        cad.setStart(LocalDate.parse(json.getString("hireDate")));
        cad.setEnd(LocalDate.parse(json.getString("contractEnd")));
        return cad;
    }

    public void addContrAdmin(ContractAdmin user) throws SQLException, ClassNotFoundException {
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement

        //Find the id of our last entry for updating the table Permament_Employee
        int empID = 0;
        String takeid = new String("SELECT * FROM employees ORDER BY employee_id DESC LIMIT 1");
        ResultSet rs = stmt.executeQuery(takeid);

        while (rs.next()) {
            empID = rs.getInt("employee_id"); //return the id
        }

        String hireAdmin = (""
                + "INSERT INTO contr_admin"
                + " VALUES ("
                + "DEFAULT,"
                + "'" + empID + " ',"
                + " ' " + user.getSalary() + " ',"
                + " ' " + ComputateFamilySubv.familySubv(empID, user.getSalary(), con) + " ',"
                + "'" + user.getStart() + " ',"
                + " ' " + user.getEnd() + " ' "
                + ")");

        try {
            stmt.executeUpdate(hireAdmin);
            System.out.println("[+] CONTRACT ADMIN EMPLOYEE TABLE SUCCESSFULLY UPDATED \n");
        } catch (SQLException ex) {
            System.out.println("[-] CONTRACT ADMIN EMPLOYEE TABLE FAILED TO UPDATED\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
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
