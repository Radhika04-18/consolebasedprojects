package com.arrays2;

public class Test2 {
	public static void main(String[]args) {
		double[] a= {9.2,20.5,30,40};
		for(int i=0; i<a.length; i++) {
			double result=Math.round(a[i]/10.0f)*10;
			System.out.println(result+"");
		}
	}

	
}
