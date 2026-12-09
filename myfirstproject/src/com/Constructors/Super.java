package com.Constructors;
////

public class Super {
	String breed="phesial";
	
	int age=3;
	Super(){
		System.out.println("super constructor called");
		
	}
	public static void main(String[]args) {
		System.out.println("main method started");
	}
}
class below extends Super{
	String breed="german shephred";
	int age=5;
	below(){
		System.out.println("below constructor called");
			
	}
	public static void main(String[]args) {
		System.out.println("main method started");
		below b1= new below();
		b1.base();
	}
	void base() {
		System.out.println("dog info");
		System.out.println("Breed:"+super.breed);
		System.out.println("Age:"+super.age);
		System.out.println("cat info");
		System.out.println("Breed:"+this.breed);
		System.out.println("Age:"+this.age);
		
		

	
		
	}
	
	
}
