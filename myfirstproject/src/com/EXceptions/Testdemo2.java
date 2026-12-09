package com.EXceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Testdemo2 {
	public static void main(String[]args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		try {
	
			System.out.println("enter a number");
			int b=sc.nextInt();
			System.out.println("enter a number");
			System.out.println("enter number");
				
		}catch(InputMismatchException ex) {
			System.out.println("enter a number");
		
		}
	}

}
