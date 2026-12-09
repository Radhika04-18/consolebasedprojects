package com.arrays;

public class Smallest4 {
	public static void main(String[]args) {
		int[]a= {1,2,7,9,23};
		for(int i=0; i<a.length; i++) {
			for(int j=i+1; j<a.length;j++) {
				if(a[i]>a[j]) {
				int temp=a[i];
				a[i]=a[j];
				a[j]=temp;
			}
		}
	}
	System.out.println("second smallest:"+a[1]);
			}
		}
