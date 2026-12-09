package com.EXceptions;

public class Testdemo {
	public static void main(String[]args) {
		String s1="Radhika";
		System.out.println(s1.length());
		try {
			String s4= null;
			System.out.println(s4.length());
		}catch(Exception e) {
			System.out.println("catch");
			System.out.println(e.toString());
			System.out.println(e);
			
			
		}
	}

}
