package com.LoanApps;

import java.util.Scanner;

public class LoanImpl implements Loan{ 
	Scanner sc=new Scanner(System.in);

	    @Override
	    public void hello() {
	        System.out.println("Hello method called from Loan");
	    }

	    @Override
	    public double getEmployeeSalary() {
	        System.out.print("Enter your salary: ");
	        double salary = sc.nextDouble();
	        return salary;
	    }

	    @Override
	    public int getEmployeeAge() {
	        System.out.print("Enter your age: ");
	        int age = sc.nextInt();
	        return age;
	    }

	    @Override
	    public int getCibilScore() {
	        System.out.print("Enter your CIBIL score: ");
	        int cibil = sc.nextInt();
	        return cibil;
	    }

	    @Override
	    public double getROI() {

	        double roi = 15.5;
	        int cibil = getCibilScore();

	        if (cibil > 800 && cibil <= 900) {
	            System.out.println("Excellent: Strong credit profile");
	            roi = 9.0;
	        }
	        else if (cibil > 770 && cibil <= 800) {
	            System.out.println("Very Good: High approval chances");
	            roi = 9.5;
	        }
	        else if (cibil > 700 && cibil <= 770) {
	            System.out.println("Good: Eligible for most loans");
	            roi = 10.0;
	        }
	        else if (cibil > 600 && cibil <= 700) {
	            System.out.println("Average: Higher interest rate");
	            roi = 12.0;
	        }
	        else if (cibil > 300 && cibil <= 600) {
	            System.out.println("Poor: High risk");
	            roi = 14.5;
	        }
	        else {
	            System.out.println("Invalid CIBIL score");
	            roi = 0;
	        }

	        return roi;
	    }
	}


