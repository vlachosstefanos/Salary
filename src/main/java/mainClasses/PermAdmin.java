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
public class PermAdmin {
    int salary, family_subv, extraSalary;
    LocalDate start_contract;

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getExtraSalary() {
        return extraSalary;
    }

    public void setExtraSalary(int extraSalary) {
        this.extraSalary = extraSalary;
    }

    public int getFamilySubv() {
        return family_subv;
    }

    public void setFamilySubv(int subv) {
        this.family_subv = subv;
    }

    public LocalDate getStart() {
        return start_contract;
    }

    public void setStart(LocalDate start) {
        this.start_contract = start;
    }

    public PermAdmin() {

    }

    public PermAdmin(LocalDate d) {
        this.start_contract = d;
    }
}
