package com.logicalstatementsfor;
import java.util.Scanner;

public class Switch {
	public static void main(String[]args) {
		System.out.println("welcome to vcube market");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a day number(1-7):");
		int day=sc.nextInt();
		switch(day) {
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("tuesday");
			break;
		case 3:
			System.out.println("wednesday");
			System.out.println("good day");
			break;
		case 4:
			System.out.println("Thursday");
			break;
		case 5:
			System.out.println("friday");
			break;
		case 6:
			System.out.println("saturday");
			break;
		case 7:
			System.out.println("sunday");
			default:
			System.out.println("invalid day");
		}
	}
}
		
