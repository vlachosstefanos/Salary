/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author cvav
 */
public class ComputateExtraSalary {

    public static int extraSal(LocalDate startDate, int sal) {
        LocalDate currDate = LocalDate.now();

        Period period = Period.between(startDate, currDate);
        int years = period.getYears();
        if (years - 1 > 0) {
            return (int) ((years - 1) * sal * 0.15);
        } else {
            return 0;
        }
    }

}
