package com.arrays;

public class minarray {
	public static void main(String[]args) {
		int[]b= {10,20,30,40,5};
		int min=b[0];
		for(int i=1; i<b.length; i++) {
			if(b[i]<min) {
				min=b[i];
			}
		}
		System.out.println("minmum="+min);
			}
		}
		
		
