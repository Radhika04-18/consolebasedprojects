package com.logicalstatements;
import java.util.Scanner;

public class Numreverse {
	public static void main(String[]args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		int rev=revofnumber(n);
		System.out.println("reverse is:"+rev);
	}
	static int revofnumber(int n) {
		
		int rev=0;
		int r=0;
		while(n>0) {
			r=n%10;
			n=n/10;
			rev=rev*10+r;
		}
		return rev;
	}
}

		
	
		
