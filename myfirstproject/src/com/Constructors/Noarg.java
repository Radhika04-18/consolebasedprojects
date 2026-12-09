package com.Constructors;

public class Noarg {
	int age=22;
	
	String name="raji";
	Noarg(){
		System.out.println("no arg constructor called");
	}
		public static void main(String[]args) {
			System.out.println("main method started");
			Noarg a = new Noarg();
			a.hey();
		}
		void hey() {
			System.out.println("age:"+age);
			System.out.println("name:"+name);
			
				
			
		}
	}

	
