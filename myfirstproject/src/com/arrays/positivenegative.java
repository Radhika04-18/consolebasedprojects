package com.arrays;

import java.util.Scanner;

public class positivenegative {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter elements of size");
		int n=sc.nextInt();
		int[] a=new int[n];
		int positive=0;
		int negative=0;
		System.out.println("enter elements of arrays");
		for(int i=0; i<n; i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0; i<n; i++) {
			if(a[i]>0) {
				positive++;
		
			}else {
				negative++;
			}
		}
		System.out.println("positive count="+positive);
		System.out.println("negative count="+negative);
	}

}
