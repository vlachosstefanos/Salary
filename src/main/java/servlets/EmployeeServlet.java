/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import database.tables.EditContractAdminTable;
import database.tables.EditContractEduTable;
import database.tables.EditEmployeeTable;
import static database.tables.EditEmployeeTable.readerToJSON;
import database.tables.EditFamilyTable;
import database.tables.EditPermAdminTable;
import database.tables.EditPermEduTable;
import java.io.BufferedReader;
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
import mainClasses.ContractAdmin;
import mainClasses.ContractEdu;
import mainClasses.Employee;
import mainClasses.PermAdmin;
import mainClasses.PermEdu;
import org.json.JSONObject;

/**
 *
 * @author asklj
 */
public class EmployeeServlet extends HttpServlet {

	/**
	 * Processes requests for both HTTP <code>GET</code> and
	 * <code>POST</code> methods.
	 *
	 * @param request servlet request
	 * @param response servlet response
	 * @throws ServletException if a servlet-specific error occurs
	 * @throws IOException if an I/O error occurs
	 */
	protected void processRequest(HttpServletRequest request, HttpServletResponse response)
		throws ServletException, IOException {

	}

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
		EditEmployeeTable emt = new EditEmployeeTable();
		String action = request.getParameter("action");
		if (action.equals("select")) {
			try {
				ArrayList<String> emp = new ArrayList<>();
				emp = emt.selectEmployee();
				if (emp.isEmpty()) {
					response.setStatus(404);
				} else {
					response.setStatus(200);
					response.getWriter().write(emp.toString());
				}
			} catch (SQLException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			} catch (ClassNotFoundException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			}
		} else {

			try {
				int id = Integer.parseInt(
					request.getParameter("action"));
				System.out.println(id);
				String emp = emt.databaseToEmployee(id);
				if (emp == null) {
					response.setStatus(404);
				} else {
					response.setStatus(200);
					response.getWriter().write(emp.toString());
				}
			} catch (SQLException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			} catch (ClassNotFoundException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			}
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

		BufferedReader reader = request.getReader();

		JSONObject json = readerToJSON(reader);

		Employee emp = new Employee();
		EditEmployeeTable emt = new EditEmployeeTable();
		emp = emt.jsonToEmployee(json);
		try {
			emt.addEmployee(emp);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException c) {
			c.printStackTrace();
		}
		//check family
		if (json.getString("marital_status").equals("married")) {
			try {
				EditFamilyTable.family(json.getInt("numberOfChildren"), json.getInt("numberOfUnderaged"));
			} catch (SQLException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			} catch (ClassNotFoundException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			}

		}

		if (json.getString("typeOfEmployee").equals("contract") && json.getString("personnel").equals("admin")) {
			ContractAdmin admC = new ContractAdmin();
			EditContractAdminTable adm = new EditContractAdminTable();
			admC = adm.jsonToContractAdmin(json);
			try {
				adm.addContrAdmin(admC);
			} catch (SQLException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			} catch (ClassNotFoundException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			}
		} else if (json.getString("typeOfEmployee").equals("contract") && json.getString("personnel").equals("edu")) {
			ContractEdu eduC = new ContractEdu();
			EditContractEduTable edu = new EditContractEduTable();
			eduC = edu.jsonToContractEdu(json);
			try {
				edu.addContrEdu(eduC);  ///to add family subv  and librarySubv
			} catch (SQLException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			} catch (ClassNotFoundException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			}
		} else if (json.getString("typeOfEmployee").equals("permanent") && json.getString("personnel").equals("edu")) {
			PermEdu eduC = new PermEdu();
			EditPermEduTable edu = new EditPermEduTable();
			eduC = edu.jsonToPermEdu(json);
			try {
				edu.addPermEdu(eduC); //to add salry family subv and reserachSubv
			} catch (SQLException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			} catch (ClassNotFoundException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			}
		} else if (json.getString("typeOfEmployee").equals("permanent") && json.getString("personnel").equals("admin")) {
			PermAdmin adminC = new PermAdmin();
			EditPermAdminTable admin = new EditPermAdminTable();
			adminC = admin.jsonToPermAdmin(json);
			try {
				admin.addPermAdmin(adminC); //to add salary and family subv
			} catch (SQLException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			} catch (ClassNotFoundException ex) {
				Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
			}
		}

	}

	@Override
	protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		BufferedReader reader = req.getReader();

		JSONObject json = readerToJSON(reader);
		String arr[] = {"name", "address", "phone_number", "department", "bank_account", "bank_name", "marital_status"};
		EditEmployeeTable emt = new EditEmployeeTable();
		for (String arr1 : arr) {
			if (!json.getString(arr1).equals("")) {
				try {
					System.out.println(arr1 + " + " + json.getString(arr1));
					if (arr1.equals("marital_status") && json.getString(arr1).equals("married")) {
						EditFamilyTable ft = new EditFamilyTable();
						ft.updateChildren(json.getInt("id"), json.getInt("numberOfChildren"), json.getInt("numberOfUnderaged"));
					}
					emt.updateEmployee(json.getInt("id"), arr1, json.getString(arr1));
				} catch (SQLException ex) {
					Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
				} catch (ClassNotFoundException ex) {
					Logger.getLogger(EmployeeServlet.class.getName()).log(Level.SEVERE, null, ex);
				}
			}

		}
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
