package com.arrays;

import java.util.Scanner;

public class Mixed {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter elements of size");
		int n=sc.nextInt();
		int[] a=new int[n];
		int even=0;
		int odd=0;
		System.out.println("enter elements of arrays");
		for(int i=0; i<n; i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0; i<n; i++) {
			if(a[i] %2==0) {
				even++;
			}else {
				odd++;
			}
		}
		System.out.println("Even count="+even);
		System.out.println("odd count="+odd);
	}
}
		
	
				
	
