package com.logicalstatements;
import java.util.Scanner;
public class Rangeprime {
	public static void main(String[]atgs) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a starting number");
		int start=sc.nextInt();
		System.out.println("enter a ending number");
		int end=sc.nextInt();
		System.out.println("main method ended");
		for(int n=start;n<=end; n++) {
			if(n<2) {
				continue;
			}
			boolean prime=true;
			for(int i=2; i<=n/2; i++) {
				if(n%i==0) {
				prime = false;
				break;
			}
		}
		if(prime) {
System.out.println("smallest prime number="+n);
          break;
		}
		}

		sc.close();
	}
}
		

		
