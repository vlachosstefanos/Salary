
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author cvav
 */
public class retireEmployee {

    public void retire(int id) throws ClassNotFoundException, SQLException {
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement

        String ret = new String("DELETE FROM family WHERE employee_id=" + id);
        stmt.executeUpdate(ret);
        ret = new String("DELETE FROM contr_admin WHERE employee_id=" + id);
        stmt.executeUpdate(ret);
        ret = new String("DELETE FROM contr_edu WHERE employee_id=" + id);
        stmt.executeUpdate(ret);
        ret = new String("DELETE FROM perm_edu WHERE employee_id=" + id);
        stmt.executeUpdate(ret);
        ret = new String("DELETE FROM perm_admin WHERE employee_id=" + id);
        stmt.executeUpdate(ret);
        ret = new String("DELETE FROM payment_status WHERE employee_id=" + id);
        stmt.executeUpdate(ret);
        ret = new String("DELETE FROM employees WHERE employee_id=" + id);
        stmt.executeUpdate(ret);

        try {
            stmt.close();
            con.close();
            System.out.println("[+] CONNECTION CLOSED\n\n\n");
        } catch (SQLException ex) {
            System.out.println("[-] CLOSE CONNECTION FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n\n\n");
        }
    }
}
