package com.oops2.abstraction;

public class Sbi implements Bank {

	@Override
	public void deposite() {
		System.out.println("deposite the money");
		
	}

	@Override
	public void withdraw() {
		System.out.println("withdraw the money from atm");
		
	}

	@Override
	public void checkbalance() {
		System.out.println("check the bank balance");
	}
}
		
	
	
	


