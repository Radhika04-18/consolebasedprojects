package com.logicalstatements;
import java.util.Scanner;

public class Sumofdigits {
	public static void main(String[]args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a numbers");
		int n=sc.nextInt();
		int sumofdigits=sum(n);
		System.out.println("sum of digits:="+sumofdigits);
	}
	static int sum(int n) {
		int sum=0;
		int r=0;
		while(n>0) {
			r=n%10;
			n=n/10;
			sum=sum+r;
		}
		return sum;
	}
}
		
