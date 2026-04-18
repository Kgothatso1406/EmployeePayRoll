/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employeepayroll;

/**
 *
 * @author Student
 */
class Employee {
    
     //attributes
    String employeeID;
    String name;
    double hourlyRate;
    double hoursWorked;
    String type;
    
    double salary;
    double bonus;
    
    //method to calculate salary and bonus
    public void calculateSalary() {
        salary = hourlyRate * hoursWorked;
        
        if (type.equalsIgnoreCase("full-time")){
            bonus = salary * 0.10;
        }else{
            bonus = salary * 0.05;
        }
    }
    //method to check overtime 
    public boolean isOvertime() {
        return hoursWorked >40;
        }
    }
    


    
