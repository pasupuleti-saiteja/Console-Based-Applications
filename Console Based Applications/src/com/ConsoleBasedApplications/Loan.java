package com.ConsoleBasedApplications;

import java.util.Scanner;

public class Loan {

    static Scanner sc = new Scanner(System.in);

    // Get Customer Name
    public String getCustomerName() {
        System.out.print("Enter Customer Name: ");
        sc.nextLine(); // Clear buffer if needed
        return sc.nextLine();
    }

    // Get Salary
    public double getSalary() {
        System.out.print("Enter Annual Salary: ");
        return sc.nextDouble();
    }

    // Get Age
    public int getAge() {
        System.out.print("Enter Age: ");
        return sc.nextInt();
    }

    // Get CIBIL Score
    public int getCibilScore() {
        System.out.print("Enter CIBIL Score: ");
        return sc.nextInt();
    }

    // Close Scanner
    public void closeScanner() {
        sc.close();
    }
}