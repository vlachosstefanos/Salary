/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import database.tables.EditContractAdminTable;
import database.tables.EditContractEduTable;
import database.tables.EditEmployeeTable;
import database.tables.EditFamilyTable;
import database.tables.EditPermAdminTable;
import database.tables.EditPermEduTable;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.Month;
import mainClasses.ContractAdmin;
import mainClasses.ContractEdu;
import mainClasses.Employee;
import mainClasses.PermAdmin;
import mainClasses.PermEdu;

/**
 *
 * @author cvav
 */
public class ExamplesDB {

    public void initValuesPayments() throws ClassNotFoundException, SQLException {
        Connection con = connectToDB.connect(); //Call function connect from connectToDB
        Statement stmt = con.createStatement(); //Create Statement
        String initValues = (""
                + "INSERT INTO values_of_payments "
                + "VALUES("
                + "DEFAULT,"
                + " ' 1200 ' ,"
                + " ' 1000 ' ,"
                + " ' 100 ' ,"
                + " ' 200 ' );");
        try {
            stmt.executeUpdate(initValues);
            System.out.println("[+] EXAMPLES FOR VALUES OF PAYMENTS\n");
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

    public void initEmployees() throws ClassNotFoundException, SQLException {

        EditEmployeeTable emt = new EditEmployeeTable();
        Employee emp;

        PermEdu permEdu;
        PermAdmin permAdm;
        ContractAdmin contAdm;
        ContractEdu contEdu;

        EditPermEduTable permEduT = new EditPermEduTable();;
        EditPermAdminTable permAdmT = new EditPermAdminTable();;
        EditContractAdminTable contrAdmT = new EditContractAdminTable();
        EditContractEduTable contrEduT = new EditContractEduTable();


        emp = new Employee("TakisA", "Single", "Papandreou 6", 678678900, "CSD", "Ethniki", 456789);
        emt.addEmployee(emp);
        permEdu = new PermEdu(LocalDate.of(2020, 4, 1));
        permEduT.addPermEdu(permEdu);

        emp = new Employee("MariaP", "Married", "Mpotsari 65", 678678440, "MATH", "Eurobank", 468789);
        emt.addEmployee(emp);
        EditFamilyTable.family(5, 3);
        permAdm = new PermAdmin(LocalDate.of(2017, 7, 25));
        permAdmT.addPermAdmin(permAdm);

        emp = new Employee("GiwtaT", "Married", "Karaiskaki 45", 678699440, "CSD", "Eurobank", 411189);
        emt.addEmployee(emp);
        EditFamilyTable.family(2, 1);
        contAdm = new ContractAdmin(1300, LocalDate.of(2017, 7, 25), LocalDate.of(2025, Month.MARCH, 7));
        contrAdmT.addContrAdmin(contAdm);

        emp = new Employee("NikosM", "Married", "Tessarou 32", 673299441, "PHY", "Alpha", 417789);
        emt.addEmployee(emp);
        EditFamilyTable.family(4, 2);
        contEdu = new ContractEdu(900, LocalDate.of(2019, 8, 20), LocalDate.of(2023, 10, 10));
        contrEduT.addContrEdu(contEdu);

        emp = new Employee("KaterinaT", "Single", "Hpeirou", 678699670, "TETY", "Eurobank", 417089);
        emt.addEmployee(emp);
        contAdm = new ContractAdmin(1150, LocalDate.of(2019, 8, 1), LocalDate.of(2026, 6, 17));
        contrAdmT.addContrAdmin(contAdm);

        emp = new Employee("PanosG", "Single", "Mpotsari 7", 678644240, "CSD", "Aplha", 123389);
        emt.addEmployee(emp);
        permAdm = new PermAdmin(LocalDate.of(2020, 7, 25));
        permAdmT.addPermAdmin(permAdm);

        emp = new Employee("TasosA", "Married", "Olympou 6", 678678922, "TETY", "Ethniki", 326789);
        emt.addEmployee(emp);
        EditFamilyTable.family(3, 2);
        permEdu = new PermEdu(LocalDate.of(2022, 4, 1));
        permEduT.addPermEdu(permEdu);

        emp = new Employee("ManosT", "Married", "Panos 25", 678694455, "CSD", "Eurobank", 611289);
        emt.addEmployee(emp);
        EditFamilyTable.family(3, 1);
        contAdm = new ContractAdmin(1900, LocalDate.of(2020, 2, 1), LocalDate.of(2030, 12, 1));
        contrAdmT.addContrAdmin(contAdm);

    }
}
