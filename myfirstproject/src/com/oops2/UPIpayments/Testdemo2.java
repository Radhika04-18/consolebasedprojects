package com.oops2.UPIpayments;
class Payment{
	String customername;
	double amount;
	Payment(String customername,double amount){
		this.customername=customername;
		this.amount=amount;
	}
	
	void makePayment() {
		System.out.println("payment succesfull");
	}
}

class UPIPayment extends Payment{
	String upiid;
	
	UPIPayment(String customername,double amount,String upiid){
		super(customername,amount);
		this.upiid=upiid;
	}
	void makePayment() {
		System.out.println("customer:"+customername);
		if(upiid.contains("@")) {
			System.out.println("valid upiid");
			System.out.println("payment successsfull");
			System.out.println("amount:"+amount);
		}
	}
}
	
class CardPayment extends Payment{
	String cardnumber;
	String cvv;
	CardPayment(String customername,double amount,String cardnumber,String cvv){
		super(customername,amount);
		this.cardnumber=cardnumber;
		this.cvv=cvv;
	}
	void makePayment() {
		System.out.println("customer:"+customername);
		if(cardnumber.length()==16 && cvv.length()==3) {
			System.out.println("valid cardnumber");
			System.out.println("card payment succesfully");
			System.out.println("amount:"+amount);
		}
	}
}
		

	
class CashPayment extends Payment{	
	double cash;
	CashPayment(String customername,double amount,double cash){
	super(customername,amount);
	this.cash=cash;
	}
	void makePayment() {
		System.out.println("customer:"+customername);
		if(cash>=amount) {
			double balance=cash-amount;
			System.out.println("cash payment successfully");
			System.out.println("amount:"+amount);
			System.out.println("balance:"+balance);
		}else {
			System.out.println("insufficient cash");
		}
		
		}
	}
			
	

public class Testdemo2 {
	public static void main(String[]args) {
		System.out.println("main method started");
		Payment p1=new UPIPayment("Radhik",1000,"radhika@oksbi");
		Payment p2=new CardPayment("Radhika",1000,"1234567890123456","123");
		Payment p3= new CashPayment("Radhika",1000,1500);
		p1.makePayment();
		p2.makePayment();
		p3.makePayment();
	}
}



		
		
	
