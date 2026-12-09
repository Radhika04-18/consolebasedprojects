package com.EXceptions;

public class Test5 {
	public static void main(String[]args) {
		System.out.println("main method started");
		try {
			System.out.println("is try ");
			System.out.println(10/0);
			System.out.println(10.5/0);
			System.out.println(0/0);
			
		}catch(Exception e) {
			System.out.println("finally");
			System.out.println("go ahead when someone is ignoring you move on and chill macha life is to short so ");
			
			
		}
	}
	

}
