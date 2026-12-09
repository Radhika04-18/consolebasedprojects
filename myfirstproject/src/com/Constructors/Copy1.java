package com.Constructors;

public class Copy1 {
	int age=22;
	String name="raj";
	String brand="royal";
	Copy1(){
		System.out.println("no arg constructor");
	}
	Copy1(Copy1 c){
		this.age=c.age;
		this.name=c.name;
		this.brand=c.brand;
		
	}
	
	public static void main(String[]args) {
		System.out.println("main method started");
		Copy1 c1=new Copy1();
		c1.display();
		Copy1 c2=new Copy1(c1);
		c2.display();
	}
	void display() {
		System.out.println("age:"+age);
		System.out.println("name:"+name);
		System.out.println("brand:"+brand);
		
	}
}
