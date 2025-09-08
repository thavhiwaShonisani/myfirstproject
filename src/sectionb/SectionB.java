/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sectionb;

import java.util.Scanner;

/**
 *
 * @author thavh
 */

//A company wants to calculate monthly salary for part-time employees and full-time employees.
// Base class 
class Employee {
    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    // Default pay (to be overridden)
    public double calculatePay() {
        return 0.0;
    }
}

// Subclass: Full-Time Employee
class FullTimeEmployee extends Employee {
    private final double salary;

    public FullTimeEmployee(String name, int id, double salary) {
        super(name, id);
        this.salary = salary;
    }

    @Override
    public double calculatePay() {
        return salary;
    }
}

// Subclass: Part-Time Employee
class PartTimeEmployee extends Employee {
    private final double hourlyRate;
    private final int hoursWorked;

    public PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}
// Main App
public class SectionB {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Array to store a maximum of 10 employees 
        Employee[] employees = new Employee[10]; 
        int count = 0;

        System.out.println(" Monthly Payroll System");

        // Menu 
        while (true) {
            System.out.println("---------------------------");
            System.out.println(" Max 10 employees");
            System.out.println("---------------------------");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Part-Time Employee");
            System.out.println("3. Print Payroll Report");
            System.out.println("4. Exit");
            System.out.println("---------------------------");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();

            if (choice == 1 && count < 10) {
                scanner.nextLine(); // clear
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("ID (1 - 100): ");
                int id = scanner.nextInt();
                System.out.print("Salary: R");
                double salary = scanner.nextDouble();
                employees[count++] = new FullTimeEmployee(name, id, salary);
                System.out.println("Captured successfully");

            } else if (choice == 2 && count < 10) {
                scanner.nextLine();
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("ID (1 - 100): ");
                int id = scanner.nextInt();
                System.out.print("Hourly Rate (Wage per hour): ");
                double rate = scanner.nextDouble();
                System.out.print("Hours Worked: ");
                int hours = scanner.nextInt();
                employees[count++] = new PartTimeEmployee(name, id, rate, hours);
                System.out.println("Captured successfully");

            } else if (choice == 3) {
                //Chatgpt
                // printing the payroll report
                System.out.println("\n" + "-".repeat(50));
                System.out.println("           PAYROLL REPORT");
                System.out.printf("%-10s %-12s %-10s%n", "ID", "Name", "Pay");
                System.out.println("-".repeat(50));
                System.out.println("-".repeat(50));

                double total = 0;
                for (int i = 0; i < count; i++) {
                    Employee e = employees[i];
                    double pay = e.calculatePay();
                    total += pay;
                    System.out.printf("%-10d %-12s R%-10.2f%n", e.getId(), e.getName(), pay);
                }
                System.out.println("-".repeat(50));
                System.out.printf("Total Paid: R%.2f%n", total);
                System.out.println("-".repeat(50));

            } else if (choice == 4) {
                System.out.println("Exiting bye...");
                break;
            } else {
                System.out.println("Invalid or list full!");
            }
        }
        scanner.close();
    }
}
 


        
    
    

