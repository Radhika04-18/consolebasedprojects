package com.logicalstatementsfor;
import java.util.Scanner;


public class Armstrong {
	public static void main(String[]args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		int r=0;
		int temp=n;
		int count=0;
		int sump=0;
		int n1=n;
		while(n1>0) {
		n1=n1/10;
		count++;
	}
	while(n>0) {
		r=n%10;
		n=n/10;
		sump=sump+(int)(Math.pow(r,count));
	}
	if(sump==temp) {
	System.out.println("Armstrong number");
    }else {
System.out.println("not armstrong number");
}
}
}
		
		
