/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainClasses;

/**
 *
 * @author asklj
 */
public class Employee {
	int employee_id, phone_number, bank_account;
	String name, address, department, bank_name, marital_status;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getEmployeeID() {
		return employee_id;
	}

	public void setEmployeeID(int employee_id) {
		this.employee_id = employee_id;
	}

	public int getPhoneNumber() {
		return phone_number;
	}

	public void setPhoneNumber(int phone_number) {
		this.phone_number = phone_number;
	}

	public int getBankAccount() {
		return bank_account;
	}

	public void setBankAccount(int bank_account) {
		this.bank_account = bank_account;
	}



	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getBankName() {
		return bank_name;
	}

	public void setBankName(String bank_name) {
		this.bank_name = bank_name;
	}

	public String getMaritalStatus() {
		return marital_status;
	}

	public void setMaritalStatus(String marital_status) {
		this.marital_status = marital_status;
	}

    public Employee(String name, String marital, String addr, int phone, String dep, String bank, int acc) {
        this.name = name;
        this.marital_status = marital;
        this.address = addr;
        this.phone_number = phone;
        this.department = dep;
        this.bank_name = bank;
        this.bank_account = acc;
    }

    public Employee() {

    }

}
