package com.arrays2;
////rounded of array//

public class Test1 {
	public static void main(String[]args) {
		int[]arr= {99,95,71,84,81,75,60};
		for(int i=0; i<arr.length; i++) {
			int result=Math.round(arr[i]/10.0f)*10;
			System.out.println(result+"");
		}
	}

}
