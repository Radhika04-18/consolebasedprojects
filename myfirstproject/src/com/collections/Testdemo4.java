package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Testdemo4 {
	public static void main(String[]args) {
		System.out.println("main method started");
		Collection<String> fruits=new ArrayList<String>();
		fruits.add("banana");
		fruits.add("papaya");
		fruits.add("grapes");
		fruits.add("promagranate");
		Collection<String> vegetables=new ArrayList<String>();
		vegetables.add("sorakaya");
		vegetables.add("kakarakaya");
		vegetables.add("brinjal");
		vegetables.add("tamoto");
		System.out.println(fruits.removeAll(vegetables));
	}
}
		
		
		
		
		
		
		
			
		
		
		
			
		
	
