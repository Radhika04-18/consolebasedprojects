package com.arrays;

public class Negative {
	public static void main(String[]args) {
		int[]a= {2,-4,6,-7};
		for(int i=0; i<a.length; i++) {
			for(int j=i+1; j<a.length; j++) {
				if(a[i]>=0&& a[j]<0) {
					int temp= a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		
			for(int i=0; i<a.length; i++) {
				System.out.println(a[i]+"");
			}
	}
}
					
					
				
