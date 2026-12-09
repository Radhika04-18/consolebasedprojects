package com.numbersystemprograms;

public class Countevens {
	public static void main(String[]args) {
		int even=0;
		int odd=0;
		int[]arr= {10,20,7,9,11,98};
		for(int i=0; i<arr.length; i++) {
			if(arr[i]%2==0) {
				even++;
			}else if(arr[i]%2!=0) {
				odd++;
			}
		}
		System.out.println("Even:"+even);
		System.out.println("odd:"+odd);
	}
}
		
				
		
