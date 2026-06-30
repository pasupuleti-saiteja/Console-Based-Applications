package com.ConsoleBasedApplications;

public class PersonalLoan extends Loan {

    public double getROI() {
        return 9.5;
    }

    public static void main(String[] args) {

        PersonalLoan p = new PersonalLoan();

        System.out.println("========== PERSONAL LOAN ==========");

        String name = p.getCustomerName();
        double salary = p.getSalary();
        int age = p.getAge();
        int cibil = p.getCibilScore();

        if (salary >= 600000 && age >= 25 && cibil >= 750) {

            System.out.println("\n***** LOAN APPROVED *****");
            System.out.println("Customer Name : " + name);
            System.out.println("Loan Type     : Personal Loan");
            System.out.println("Rate of Interest : " + p.getROI() + "%");

        } else {

            System.out.println("\n***** LOAN REJECTED *****");
        }

        p.closeScanner();
    }
}