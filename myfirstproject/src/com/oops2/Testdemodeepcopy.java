package com.oops2;
class Customer{
	int cid;
	String cname;
	Address address;
	public Customer(int cid, String cname, Address address) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.address = address;
	}
	Public Customer(Customer cus1) {
		this.cid= cus1.cid;
		
		
		
	}
	
}









class Address{
	String city;

	public Address(String city) {
		super();
		this.city = city;
	}
}

public class Testdemodeepcopy {

}
