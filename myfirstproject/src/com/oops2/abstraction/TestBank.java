package com.oops2.abstraction;

public class TestBank {
	public static void main(String[]args) {
		System.out.println("main method started");
		System.out.println("about sbi");
		Sbi s=new Sbi();
		s.deposite();
		s.withdraw();
		s.checkbalance();
		
	}

}
