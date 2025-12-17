/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database.tables;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.sql.PreparedStatement;
import database.connectToDB;
import java.util.logging.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Level;
import mainClasses.Employee;
import org.json.JSONObject;

/**
 *
 */
public class EditEmployeeTable {

    public static JSONObject readerToJSON(BufferedReader reader) throws IOException {
        StringBuilder sb = new StringBuilder();
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append('\n');
            }
        } finally {
            reader.close();
        }
        JSONObject json = new JSONObject(sb.toString());
        return json;
    }

    public String employeeToJSON(Employee emp) {
        Gson gson = new Gson();
        String json = gson.toJson(emp, Employee.class);
        return json;
    }

    public Employee jsonToEmployee(JSONObject json) throws IOException {

        Employee emp = new Employee();
        emp.setName(json.getString("name"));
        emp.setMaritalStatus(json.getString("marital_status"));
        emp.setAddress(json.getString("address"));
        emp.setPhoneNumber(json.getInt("phone_number"));
        emp.setDepartment(json.getString("department"));
        emp.setBankName(json.getString("bank_name"));
        emp.setBankAccount(json.getInt("bank_account"));

        return emp;
    }

    public void addEmployee(Employee emp)
            throws SQLException, ClassNotFoundException {

        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement

        String createEmployee = new String(" "
                + "INSERT INTO employees"
                + " VALUES ("
                + "DEFAULT,"
                + "'" + emp.getName() + "',"
                + "'" + emp.getMaritalStatus() + "',"
                + "'" + emp.getAddress() + "',"
                + "'" + emp.getPhoneNumber() + "',"
                + "'" + emp.getDepartment() + "',"
                + "'" + emp.getBankName() + "',"
                + "'" + emp.getBankAccount() + "'"
                + ")"
        );

        try {
            stmt.executeUpdate(createEmployee);
            System.out.println("[+] EMPLOYEE CREATED SUCCESSFULLY. NAME OF EMPLOYEE: " + emp.getName() + " \n");
        } catch (SQLException ex) {
            System.out.println("[-] INSERT EMPLOYEE FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
        }

        //Close connection to DB
        try {
            stmt.close();
            con.close();
            System.out.println("[+] EPLOYEE CONNECTION CLOSED\n\n\n");
        } catch (SQLException ex) {
            System.out.println("[-] CLOSE CONNECTION FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n\n\n");
        }
    }

    public ArrayList<String> selectEmployee() throws SQLException, ClassNotFoundException {
        Connection con = connectToDB.connect();
        Statement stmt = con.createStatement();
        ArrayList<String> employees = new ArrayList<>();
        ResultSet rs;
        try {
            rs = stmt.executeQuery("SELECT employee_id, name FROM employees");
            while (rs.next()) {
                String json = connectToDB.getResultsToJSON(rs);
                employees.add(json);
            }
            System.out.println(employees);
            return employees;

        } catch (SQLException e) {
            System.err.println("Got an exception! ");
            System.err.println(e.getMessage());
        }
        return null;
    }

    public String databaseToEmployee(int id) throws SQLException, ClassNotFoundException {
        Connection con = connectToDB.connect();
        Statement stmt = con.createStatement();
        ResultSet rs;
        try {
            rs = stmt.executeQuery("SELECT * FROM employees WHERE employee_id = '" + id + "'");
            rs.next();
            String json = connectToDB.getResultsToJSON(rs);
            System.out.println(json);
            return json;

        } catch (SQLException e) {
            System.err.println("Got an exception! ");
            System.err.println(e.getMessage());
        }
        return null;
    }

    public void updateEmployee(int id, String column, String update) throws SQLException, ClassNotFoundException {
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement
        String query = "UPDATE employees SET " + column + " = '" + update + "'" + " WHERE employee_id = '" + id + "'";
        System.out.println(query);
        stmt.executeUpdate(query);

    }

    public static ArrayList<JSONObject> showallemployees() throws SQLException {
        String q = new String("SELECT * FROM employees");
        ArrayList<JSONObject> json = new ArrayList<JSONObject>();
        Connection c;
        try {
            c = connectToDB.connect();
            Statement stmt = c.createStatement();
            ResultSet rs = stmt.executeQuery(q);
            while (rs.next()) {
                JSONObject obj = new JSONObject();
                obj.put("employee_id", rs.getString("employee_id"));
                obj.put("name", rs.getString("name"));
                obj.put("marital_status", rs.getString("marital_status"));
                obj.put("address", rs.getString("address"));
                obj.put("phone_number", rs.getString("phone_number"));
                obj.put("department", rs.getString("department"));
                obj.put("bank_name", rs.getString("bank_name"));
                obj.put("bank_account", rs.getString("bank_account"));
                json.add(obj);
            }
            rs.close();
            stmt.close();
            c.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(EditEmployeeTable.class.getName()).log(Level.SEVERE, null, ex);
        }
        return json;
    }

    public static ArrayList<JSONObject> showallcontractemployees() throws SQLException, ClassNotFoundException {
        String q = new String("SELECT e.employee_id, e.name, e.bank_account, u.salary, u.family_subv, u.library_subv, ps.total_salary, ps.last_date_paid\n"
                + "FROM employees e\n"
                + "INNER JOIN (\n"
                + "    SELECT employee_id, salary, family_subv, library_subv\n"
                + "    FROM contr_edu\n"
                + "    UNION ALL\n"
                + "    SELECT employee_id, salary, family_subv, NULL as library_subv\n"
                + "    FROM contr_admin\n"
                + ") u ON e.employee_id = u.employee_id\n"
                + "INNER JOIN payment_status ps ON e.employee_id = ps.employee_id");
        ArrayList<JSONObject> json = new ArrayList<JSONObject>();
        Connection c = connectToDB.connect();
        Statement stmt = c.createStatement();
        ResultSet rs = stmt.executeQuery(q);
        while (rs.next()) {
            JSONObject obj = new JSONObject();
            obj.put("employee_id", rs.getString("employee_id"));
            obj.put("name", rs.getString("name"));
            obj.put("bank_account", rs.getString("bank_account"));
            obj.put("salary", rs.getString("salary"));
            obj.put("family_subv", rs.getString("family_subv"));
            if (rs.getString("library_subv") == null) {
                obj.put("library_subv", "-");
            } else {
                obj.put("library_subv", rs.getString("library_subv"));
            }
            obj.put("total_salary", rs.getString("total_salary"));
            obj.put("last_date_paid", rs.getString("last_date_paid"));
            json.add(obj);
        }

        stmt.close();
        c.close();
        return json;
    }

    public static ArrayList<JSONObject> showallpermanentemployees() throws SQLException {
        String q = new String("SELECT e.employee_id, e.name, e.bank_account, u.salary, u.extra_salary,u.family_subv, u.research_subv, ps.total_salary, ps.last_date_paid\n"
                + "FROM employees e\n"
                + "INNER JOIN (\n"
                + "SELECT employee_id, salary,extra_salary, family_subv, research_subv\n"
                + "FROM perm_edu\n"
                + "UNION ALL\n"
                + "SELECT employee_id, salary,extra_salary, family_subv, NULL as research_subv\n"
                + "FROM perm_admin) u ON e.employee_id = u.employee_id\n"
                + "INNER JOIN payment_status ps ON e.employee_id = ps.employee_id");
        ArrayList<JSONObject> json = new ArrayList<JSONObject>();
        Connection c;
        try {
            c = connectToDB.connect();
            Statement stmt = c.createStatement();
            ResultSet rs = stmt.executeQuery(q);
            while (rs.next()) {
                JSONObject obj = new JSONObject();
                obj.put("employee_id", rs.getString("employee_id"));
                obj.put("name", rs.getString("name"));
                obj.put("bank_account", rs.getString("bank_account"));
                obj.put("salary", rs.getString("salary"));
                obj.put("family_subv", rs.getString("family_subv"));
                obj.put("extra_salary", rs.getString("extra_salary"));
                if (rs.getString("research_subv") == null) {
                    obj.put("research_subv", "-");
                } else {
                    obj.put("research_subv", rs.getString("research_subv"));
                }
                obj.put("total_salary", rs.getString("total_salary"));
                obj.put("last_date_paid", rs.getString("last_date_paid"));
                json.add(obj);
            }
            System.out.println(json);
            rs.close();
            stmt.close();
            c.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(EditEmployeeTable.class.getName()).log(Level.SEVERE, null, ex);
        }
        return json;
    }

    public static ArrayList<JSONObject> showalladminemployees() throws SQLException {
        String q = new String("SELECT e.employee_id, e.name, e.bank_account, u.salary, u.extra_salary,u.family_subv, ps.total_salary, ps.last_date_paid\n"
                + "FROM employees e\n"
                + "INNER JOIN (\n"
                + "SELECT employee_id, salary,family_subv,extra_salary\n"
                + "FROM perm_admin\n"
                + "UNION ALL\n"
                + "SELECT employee_id, salary, family_subv, NULL as extra_salary\n"
                + "FROM contr_admin) u ON e.employee_id = u.employee_id\n"
                + "INNER JOIN payment_status ps ON e.employee_id = ps.employee_id");
        ArrayList<JSONObject> json = new ArrayList<JSONObject>();
        Connection c;
        try {
            c = connectToDB.connect();
            Statement stmt = c.createStatement();
            ResultSet rs = stmt.executeQuery(q);
            while (rs.next()) {
                JSONObject obj = new JSONObject();
                obj.put("employee_id", rs.getString("employee_id"));
                obj.put("name", rs.getString("name"));
                obj.put("bank_account", rs.getString("bank_account"));
                obj.put("salary", rs.getString("salary"));
                obj.put("family_subv", rs.getString("family_subv"));
                obj.put("extra_salary", rs.getString("extra_salary"));
                if (rs.getString("extra_salary") == null) {
                    obj.put("extra_salary", "-");
                } else {
                    obj.put("extra_salary", rs.getString("extra_salary"));
                }
                obj.put("total_salary", rs.getString("total_salary"));
                obj.put("last_date_paid", rs.getString("last_date_paid"));
                json.add(obj);
            }
            rs.close();
            stmt.close();
            c.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(EditEmployeeTable.class.getName()).log(Level.SEVERE, null, ex);
        }

        return json;
    }

    public static ArrayList<JSONObject> showalleduemployees() throws SQLException {
        String q = new String("SELECT e.employee_id, e.name, e.bank_account, u.salary, u.extra_salary,u.family_subv,u.research_subv,u.library_subv, ps.total_salary, ps.last_date_paid\n"
                + "FROM employees e\n"
                + "INNER JOIN (\n"
                + "SELECT employee_id, salary,family_subv,extra_salary,research_subv, NULL as library_subv\n"
                + "FROM perm_edu\n"
                + "UNION ALL\n"
                + "SELECT employee_id, salary, family_subv, NULL as extra_salary,NULL as research_subv,library_subv\n"
                + "FROM contr_edu) u ON e.employee_id = u.employee_id\n"
                + "INNER JOIN payment_status ps ON e.employee_id = ps.employee_id");
        ArrayList<JSONObject> json = new ArrayList<JSONObject>();
        Connection c;
        try {
            c = connectToDB.connect();
            Statement stmt = c.createStatement();
            ResultSet rs = stmt.executeQuery(q);
            while (rs.next()) {
                JSONObject obj = new JSONObject();
                obj.put("employee_id", rs.getString("employee_id"));
                obj.put("name", rs.getString("name"));
                obj.put("bank_account", rs.getString("bank_account"));
                obj.put("salary", rs.getString("salary"));
                obj.put("family_subv", rs.getString("family_subv"));
                if (rs.getString("extra_salary") == null) {
                    obj.put("extra_salary", "-");
                } else {
                    obj.put("extra_salary", rs.getString("extra_salary"));
                }
                if (rs.getString("library_subv") == null) {
                    obj.put("library_subv", "-");
                } else {
                    obj.put("library_subv", rs.getString("library_subv"));
                }
                if (rs.getString("research_subv") == null) {
                    obj.put("research_subv", "-");
                } else {
                    obj.put("research_subv", rs.getString("research_subv"));
                }
                obj.put("total_salary", rs.getString("total_salary"));
                obj.put("last_date_paid", rs.getString("last_date_paid"));
                json.add(obj);
            }
            System.out.println(json);
            rs.close();
            stmt.close();
            c.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(EditEmployeeTable.class.getName()).log(Level.SEVERE, null, ex);
        }

        return json;
    }

}
