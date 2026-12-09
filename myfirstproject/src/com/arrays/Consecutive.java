package com.arrays;

public class Consecutive {
	public static void main(String[]args) {
		int[] a= {1,2,3,4,5,6};
		boolean hr=true;
		
		for(int i=0;i<a.length-1; i++) {
			if(a[i+1]!= a[i]+1) {
				hr=false;
				break;
			}
		}
		if(hr==true) {
			System.out.println("consecutive");
		}else{
			System.out.println("not consecutive");
			}
	}
}
		
