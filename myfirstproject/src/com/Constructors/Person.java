package com.Constructors;

public class Person {
	String name="raji";
	int age=22;
	double salary;
	public Person() {
		System.out.println("no arg constructor");
	}
	public Person(String name, int age, double salary) {
		System.out.println("Person constructor called");
		super();
		System.out.println("3 arg constructor");
	
		this.name = name;
		this.age = age;
		this.salary = salary;
	}



	public static void main(String[]args) {
		System.out.println("main method started");
		
	}

}
class Customer1 extends Person{
	public static void main(String[]args) {
		System.out.println("main method started");
		Customer1 C1=new Customer1();
		C1.life();
	}
	void life() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		
		System.out.println("Salary:"+salary);
	}
}
