package com.Constructors;
///// this() using 1 to 5 arg  constructor chaining////

public class Car {
	String brand;
	String model;
	Double price;
	int  year;
	String color;
	Car(){
		this("ntr","royal");
		System.out.println("no arg constructor called");
	}
	Car(String brand,String model){
		this(brand,model,100000.00);
		System.out.println("2 arg constructor called");
	}
	Car(String brand,String model,Double price){
		this(brand,model,price,2026);
		System.out.println("3 arg constructor called");
		
	}
	Car(String brand,String model,Double price,int year){
		this(brand,model,price,year,"black");
		System.out.println("4 arg constructor called");
		
	}
	Car(String brand,String model,Double price,int year,String color){
		this.brand=brand;
		this.model=model;
		this.price=price;
		this.year=year;
		this.color=color;
	}
	public static void main(String[]args) {
		System.out.println("main method started");
		Car c1= new Car();
		c1.show();
	}
	void show() {
		System.out.println("brand:"+brand);
		System.out.println("model:"+model);
		System.out.println("price:"+price);
		System.out.println("year:"+year);
		System.out.println("color:"+color);
	}
	
	
	

}
