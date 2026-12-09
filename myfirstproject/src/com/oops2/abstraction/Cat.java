package com.oops2.abstraction;

public class Cat implements Animal {
	@Override
	public void sound() {
		System.out.println("cat sound meow");
	}
	public void eat() {
		System.out.println("cat can eat rat ");
		
	}
	public void walk() {
		System.out.println("cat can walk cat");
	}
	
	

}
