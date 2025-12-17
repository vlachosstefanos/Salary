/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author cvav
 */
public class ComputateFamilySubv {

    public static int familySubv(int id, int salary, Connection con) throws ClassNotFoundException, SQLException {
        Statement stmt = con.createStatement();
        int subv = 0;
        String mm = null;
        String isMarried = new String(""
                + "SELECT marital_status FROM employees WHERE employee_id=" + id + ";");
        ResultSet rs = stmt.executeQuery(isMarried);
        while (rs.next()) {
            mm = rs.getString("marital_status");
        }
        if ("Married".equals(mm)) {

            String findSubv = new String(""
                    + "SELECT number_under_age_children FROM family WHERE employee_id=" + id + ";");

            rs = stmt.executeQuery(findSubv);
            while (rs.next()) {
                subv = rs.getInt("number_under_age_children");
            }
            subv = (int) ((salary * 0.05) * (subv + 1));
        }

        stmt.close();

        return subv;
    }
}
