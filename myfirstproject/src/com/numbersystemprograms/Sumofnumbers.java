package com.numbersystemprograms;

public class Sumofnumbers {
	public static void main(String[]args) {
		System.out.println("main method started");
		int n=12345;
		int sum=0;
		while(n>0) {
			int rem=n%10;
			sum=sum+rem;
			n=n/10;
		}
		System.out.println("Sum:"+sum);
			
		}
		
	}


