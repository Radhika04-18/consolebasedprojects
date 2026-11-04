package com.logicalstatementsfor;
import java.util.Scanner;

public class Factorial {
	public static void main(String[]args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int num=sc.nextInt();
		int sum=0;;
		for(int i=1; i<=num; i++) {
			if(i%3== 0 && i%5==0) {
			sum=sum+i;
			}
		}
		System.out.println("sum=+sum");
	}
}
			
			
		
		
		
		
		
