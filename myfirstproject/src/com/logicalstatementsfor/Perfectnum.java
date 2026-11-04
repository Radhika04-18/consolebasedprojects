package com.logicalstatementsfor;
import java.util.Scanner;

public class Perfectnum {
	public static void main(String[]args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int num=sc.nextInt();
		int sum=0;
		for(int i=1; i<=num/2; i++) {
			if(num%i==0) {
				sum=sum+i;
			}
		}
				if(sum==num) {
					System.out.println("Perfect num");
				}else {
					System.out.println("Not a perfect num");
				}
			}
		}

		
	
	
				
		

