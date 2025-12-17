/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainClasses;

import java.time.LocalDate;

/**
 *
 * @author cvav
 */
public class ContractEdu {
    int salary, family_subv, library_subv;
    LocalDate start_contract, end_contract;

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getFamilySubv() {
        return family_subv;
    }

    public void setFamilySubv(int subv) {
        this.family_subv = subv;
    }

    public int getLibrarySubv() {
        return library_subv;
    }

    public void setLibrarySubv(int subv) {
        this.library_subv = subv;
    }

    public LocalDate getStart() {
        return start_contract;
    }

    public void setStart(LocalDate start) {
        this.start_contract = start;
    }

    public LocalDate getEnd() {
        return end_contract;
    }

    public void setEnd(LocalDate end) {
        this.end_contract = end;
    }

    public ContractEdu() {

    }

    public ContractEdu(int salary, LocalDate d, LocalDate d2) {
        this.salary = salary;
        this.start_contract = d;
        this.end_contract = d2;
    }
}
