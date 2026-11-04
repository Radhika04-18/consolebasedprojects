package com.logicalstatements;
import java.util.Scanner;


public class Count {
	public static void main(String[]args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		int count=0;
		while(n>0) {
			int digit =n%10;
			n=n/10;
			if(digit%2==0) {
				count++;
			}
		}
		System.out.println("number of even digits="+count);
		}
	}

			
		
	
