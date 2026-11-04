package com.LoanApps;

public class HomeLoan extends LoanImpl{

	    public void checkHomeLoanEligibility() {

	        double salary = getEmployeeSalary();
	        int age = getEmployeeAge();

	        if (age >= 21 && age <= 65 && salary >= 30000) {

	            System.out.println("Congratulations! Eligible for Home Loan");

	            double roi = getROI();

	            if (roi > 0) {
	                System.out.println("Home Loan ROI: " + roi + "%");
	            }

	        } else {
	            System.out.println("Not Eligible for Home Loan");
	        }
	    }
	}


