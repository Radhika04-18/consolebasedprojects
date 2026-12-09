package com.arrays;

public class Searchelement {
	public static void main(String[]args) {
		int[]a= {10,20,30,40,50};
		int search=40;
		boolean be=true;
		for(int i=0; i<a.length;i++) {
			if(search==a[i]) {
				be=true;
				System.out.println("element found at index"+i);
				break;
			}
		}
		if(be=false) {
			System.out.println("not found ");
		
			
			}
		}
	}


