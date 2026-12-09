package com.arrays;

public class Min1 {
	public static void main(String[]args) {
		int[]a= {10,20,30,40};
		int min=a[0];
		for(int i=0; i<a.length; i++) {
			if(a[0]<min) {
				min=a[i];
			}
		}
		System.out.println("Min:"+min);
	}
}
		
		
		
	
