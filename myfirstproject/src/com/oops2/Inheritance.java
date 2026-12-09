package com.oops2;
class Account{
	double balance=100000.00;
	long accounNumber=12345;
	void openAccount(){
		System.out.println("welcome vcube binding");
		System.out.println("your accoount has been open successfully");
	}
	void displayAccountDetails() {
		System.out.println("your account details are:");
	}
}
class BankAccount extends Account{
	void deposite(double amount) {
		System.out.println("Deposite amount is:"+amount);
		balance=balance+amount;
		checkBalance();
	}
	void withdraw(double amount) {
		System.out.println("withdraw amount is:"+amount);
		balance=balance-amount;
		checkBalance();
	}
	void checkBalance() {
		System.out.println("the currentbalance is:"+balance);
		
	}
}


public class Inheritance {
	public static void main(String[]args) {
		
	}

}
