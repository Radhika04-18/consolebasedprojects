package com.Constructors;

public class Motor {
	String name;
	int id;
	String color;
	double price;
	Motor(String name, int id, String color, double price) {
		System.out.println("parameterized constructors");
    	
		
		this.name = name;
		this.id = id;
		this.color = color;
		this.price = price;
	}
	
	public static void main(String[]args) {
		System.out.println("main method started");
		Motor m1=new Motor("royal",100,"red",100000.00);
		m1.getmotor();
		Motor m2=new Motor("hero",30,"black",2000000.00);
		m2.getmotor();
				
		
	}
	void getmotor() {
		System.out.println("name:"+name);
		System.out.println("id:"+id);
		System.out.println("color:"+color);
		System.out.println("price:"+price);
		
		
		
	}

}
