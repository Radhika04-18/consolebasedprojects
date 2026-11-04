package com.LoanApps;

public class LoanMain {
	

	    public static void main(String[] args) {

	        // Creating child class object
	        PersonalLoan personalLoan = new PersonalLoan();

	        personalLoan.hello();

	        personalLoan.checkPersonalLoanEligibility();
	        HomeLoan h1= new HomeLoan();
	        h1.hello();
	        h1.checkHomeLoanEligibility();
	        
	        
	        
	    }
	}


