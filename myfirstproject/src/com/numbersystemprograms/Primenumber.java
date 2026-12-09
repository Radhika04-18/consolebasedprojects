package com.numbersystemprograms;

public class Primenumber {
	public static void main(String[]args) {
		System.out.println("main method started");
		int num=7;
		int count=0;
		for(int i=1; i<=num; i++) {
			if(num%i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("prime number");
		}else {
			System.out.println("not a prime number");
		}
	}
}
			
				
	
				
		

