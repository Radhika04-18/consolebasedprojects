package com.logicalstatements;
import java.util.Scanner;

public class Testdemo2 {
	public static void main(String[]args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age");
		int age=sc.nextInt();
		if(age>10) {
			System.out.println("congratulations");
			System.out.println("you get a job");
		}else {
			System.out.println("good boy");
		}
	}
		
		
		
	}
	


