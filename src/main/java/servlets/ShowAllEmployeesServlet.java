/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servlets;

import database.tables.EditEmployeeTable;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.json.JSONObject;

/**
 *
 * @author vlach
 */
public class ShowAllEmployeesServlet extends HttpServlet {

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<table>\n"
                    + "  <tr>\n"
                    + "    <th>EMPLOYEE ID</th>\t\n"
                    + "    <th>NAME</th>\t\n"
                    + "    <th>MARITAL STATUS</th>\t\n"
                    + "    <th>ADDRESS</th>\t\n"
                    + "    <th>PHONE NUMBER</th>\t\n"
                    + "    <th>DEPARTMENT</th>\t\n"
                    + "    <th>BANK NAME</th>\t\n"
                    + "    <th>BANK ACCOUNT</th>\t\n"
                    + "  </tr>");

            ArrayList<JSONObject> json = EditEmployeeTable.showallemployees();
            for (JSONObject j : json) {
                out.println("<tr>");
                out.println("<td>" + (String) j.getString("employee_id") + "</td>");
                out.println("<td>" + (String) j.get("name") + "</td>");
                out.println("<td>" + (String) j.get("marital_status") + "</td>");
                out.println("<td>" + (String) j.get("address") + "</td>");
                out.println("<td>" + (String) j.get("phone_number") + "</td>");
                out.println("<td>" + (String) j.get("department") + "</td>");
                out.println("<td>" + (String) j.get("bank_name") + "</td>");
                out.println("<td>" + (String) j.get("bank_account") + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");

        } catch (SQLException ex) {
            Logger.getLogger(ShowAllEmployeesServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
