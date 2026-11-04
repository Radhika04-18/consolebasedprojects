package com.Constructors;

public class Customer {
	int id;
	String name;
	String city;
	Customer(int id, String name,String city){
		this.id=id;
		this.name=name;
		this.city=city;
		
		System.out.println("parameterized consructor");
	}
 public static void main(String[]args) {
	 System.out.println("main method started");
	 Customer c1=new Customer(10,"raji","hyd");
	 c1.show();
 }
 void show() {
	 System.out.println("id:"+id);
	 System.out.println("name:"+name);
	 System.out.println("city:"+city);
	 
	 
 }
	

}
