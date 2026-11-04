package com.arrays;

public class Avaragearray {
	public static void main(String[]args) {
		int [] marks= {10,20,30,40};
		int sum=0;
		for(int i=0;i<marks.length; i++) {
			sum=sum+(marks[i]);
		}
		 int avg =sum/marks.length;
		System.out.println (avg);
	}
}
