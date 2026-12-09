package com.EXceptions;

import java.util.Scanner;

public class TestExce {
	public static void main(String[]args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("enter a number");
			int a=sc.nextInt();
			System.out.println("enter a another number");
			int b=sc.nextInt();
			System.out.println(a/b);
		}catch(ArithmeticException e) {
			System.out.println("something went wrong");
		}
	}
}
