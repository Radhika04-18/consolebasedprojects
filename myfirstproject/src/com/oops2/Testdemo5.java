package com.oops2;
abstract class Animal{
	public static void main(String[]args) {
	}
	
	String sound () {
		return "bow ";
	}
class Dog extends Animal{	
	
	public static void main(String[]args) {
	}
		String sound() {
			return "bow";
		}
}


public class Testdemo5 {
	public static void main(String[]args) {
	System.out.println("main method started");
	Dog d=new Dog();
	Animal a =new Animal();
	d.sound();
	a.sound();
	}
}

