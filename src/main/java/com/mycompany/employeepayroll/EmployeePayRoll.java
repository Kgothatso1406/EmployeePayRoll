/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employeepayroll;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class EmployeePayRoll {
    public static void main(String[] args) {

//Scanner object to allow user input
        Scanner input = new Scanner(System.in);
        
        
        //declaring a object for employee class
        Employee employee = new Employee();
      
        
        int choice;
        
        do {
            System.out.println("\n--- Employyee Payroll System ---");
            System.out.println("1. Enter Employee Details");
            System.out.println("2. View Employee Details");
            System.out.println("3. Exit");
            System.out.println("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();
            
            if  (choice == 1) {
           System.out.print("Enter Employee ID: ");
          employee.employeeID  = input.nextLine();
          
            System.out.print("Enter Name: ");
          employee.name  = input.nextLine();
          
           System.out.print("Enter Hourly Rate: ");
          employee.hourlyRate  = input.nextDouble();
          
           System.out.print("Enter Hours Worked: ");
          employee.hoursWorked  = input.nextDouble();
          input.nextLine();
          
           System.out.print("Enter Type(Full- Time/Part- Time): ");
          employee.type  = input.nextLine();
          
          //Call a method
          employee.calculateSalary();
          
          
           System.out.println("Details Saved!");
           
            } else if (choice ==2){
                
                 System.out.println("\n--- Emplpoyee Details ---");
                  System.out.println("ID: " + employee.employeeID);
                   System.out.println("Name: " + employee.name);
                    System.out.println("Salary: R " + employee.salary);
                     System.out.println("Bonus: R " + employee.bonus);
                     
                     if (employee.isOvertime()) {
                      System.out.println("Overtime: Yes");
                     }else{
                          System.out.println("Overtime: No ");
                     }
            }
        }while (choice != 3);
        
        
        input.close();
                     
}
}



          
          
                
                
            
      
 
