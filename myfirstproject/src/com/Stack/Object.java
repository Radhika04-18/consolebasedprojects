package com.Stack;

public class Object {
	int age=22;
	String name="raji";
	void display() {
		System.out.println("main method started");
	}
	public static void main(String[]args) {
	Object o=new Object();
	o.display();
	System.out.println("age:"+o.age);
	System.out.println("name:"+o.name);
	
	
}
}
