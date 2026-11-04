package com.arrays;

public class maxarray {
	public static void main(String[]args) {
		int[] amma= {2,7,8,9,4};
		int max=amma[0];
		for(int i=1; i<amma.length; i++) {
			if(amma[i]>max) {
				max=amma[i];
			}
		}
		System.out.println("maximum="+max);
			}
}
