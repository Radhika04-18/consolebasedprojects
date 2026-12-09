package com.oops2.abstraction;

public class Dog implements Animal {

	@Override
	public void sound() {
		System.out.println("dog can sound bow bow ");
		
	}

	@Override
	public void eat() {
		System.out.println("dog can eat achhh");
		
	}

	@Override
	public void walk() {
		System.out.println("dog can walk anything they comfort jone");
		
	}

}
