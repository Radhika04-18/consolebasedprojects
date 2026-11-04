package com.logicalstatements;
import java.util.Scanner;

public class Primenum {
	public static void main(String[]args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("how many numbers you want to enter prime numbers");
		int n=sc.nextInt();
		int count=0;
		for(int i=1; i<=n; i++) {
			if(n%i==0) {
			}
		}
		if(count==2) {
			System.out.println("prime number");
		}else {
			System.out.println("not a prime number");
		}
	}
}
