package com.Constructors;

public class Parent {
	String breed="persian";
	int age=4;
	Parent(){
		System.out.println("parent constructor called");
	}
	public static void main(String[]args){
		System.out.println("main method started");
	}
}

class child extends Parent {
	child(){
		System.out.println("child constructor called");
	}
	public static void main(String[]args) {
		System.out.println("main method started");
		child c = new child();
		c.animalinfo();
	}



	void animalinfo(){
		System.out.println("Breed:"+breed);
		System.out.println("Age:"+age);
	}
	}
	
		

			