package com.numbersystemprograms;

public class Armstrong {
	public static void main(String[]args) {
		int n=153;
		int temp=n;
		int sum=0;
		while(n>0) {
			int rem=n%10;
			sum=sum+rem*rem*rem;
			n= n/10;
		}
			if(temp==sum) {
				System.out.println("Armstrongnumber");
			}else {
				System.out.println("not a armstrong number");
			}
		}
	}

					

