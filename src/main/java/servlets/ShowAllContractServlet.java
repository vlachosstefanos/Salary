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
public class ShowAllContractServlet extends HttpServlet {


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
        try ( PrintWriter out = response.getWriter()) {
            out.println("<table>\n"
                    + "  <tr>\n"
                    + "    <th>EMPLOYEE ID</th>\t\n"
                    + "    <th>NAME</th>\t\n"
                    + "    <th>BANK ACCOUNT</th>\t\n"
                    + "    <th>SALARY</th>\t\n"
                    + "    <th>FAMILY SUBV</th>\t\n"
                    + "    <th>LIBRARY SUBV</th>\t\n"
                    + "    <th>TOTAL SALARY</th>\t\n"
                    + "    <th>LAST DATE PAID</th>\t\n"
                    + "  </tr>");

            ArrayList<JSONObject> json = EditEmployeeTable.showallcontractemployees();


            for (JSONObject j : json) {

                out.println("<tr>");
                out.println("<td>" + (String) j.get("employee_id") + "</td>");
                out.println("<td>" +(String) j.get("name") + "</td>");
                out.println("<td>" + (String) j.get("bank_account")+ "</td>");
                out.println("<td>" +  (String) j.get("salary") + "</td>");
                out.println("<td>" + (String) j.get("family_subv") + "</td>");
                out.println("<td>" + (String) j.get("library_subv")+ "</td>");
                out.println("<td>" + (String) j.get("total_salary")+ "</td>");
                out.println("<td>" + (String) j.get("last_date_paid")+ "</td>");
                out.println("</tr>");
            }
            out.println("</table>");

        } catch (SQLException ex) {
            Logger.getLogger(ShowAllEmployeesServlet.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ShowAllContractServlet.class.getName()).log(Level.SEVERE, null, ex);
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
