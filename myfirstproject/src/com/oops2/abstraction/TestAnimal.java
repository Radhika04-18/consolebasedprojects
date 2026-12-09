package com.oops2.abstraction;

public class TestAnimal {
	public static void main(String[]args) {
		System.out.println("welcome to animal forest");
		System.out.println("cat info");
		Animal c= new Cat();
		c.eat();
		c.sound();
		c.walk();
		Animal d=new Dog();
		d.eat();
		d.sound();
		d.walk();
	
	}

}
