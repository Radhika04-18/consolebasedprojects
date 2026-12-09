package com.Constructors;
////no arg constructor////

public class Bike {
	String brand;
	String color;
	double price;
	int year;
	Bike(){
		System.out.println("no arg constructor");
		brand="royal";
		color="black";
		price=200000.00;
		year=2026;
	}
	public static void main(String[]args) {
		System.out.println("welcome to bike shorum ");
		Bike b=new Bike();
		b.Bikeinfo();
	}
   void Bikeinfo() {
	   System.out.println("brand:"+brand);
	   System.out.println("color:"+color);
	   System.out.println("price:"+price);
	   System.out.println("year:"+year);
	   
   }
}
		
	
    	
		
