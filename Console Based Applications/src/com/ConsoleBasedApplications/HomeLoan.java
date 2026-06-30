package com.ConsoleBasedApplications;

public class HomeLoan extends Loan {

    public double getROI() {
        return 7.5;
    }

    public static void main(String[] args) {

        HomeLoan h = new HomeLoan();

        System.out.println("========== HOME LOAN ==========");

        String name = h.getCustomerName();
        double salary = h.getSalary();
        int age = h.getAge();
        int cibil = h.getCibilScore();

        if (salary >= 400000 && age >= 21 && cibil >= 700) {

            System.out.println("\n***** LOAN APPROVED *****");
            System.out.println("Customer Name : " + name);
            System.out.println("Loan Type     : Home Loan");
            System.out.println("Rate of Interest : " + h.getROI() + "%");

        } else {

            System.out.println("\n***** LOAN REJECTED *****");
        }

        h.closeScanner();
    }
}