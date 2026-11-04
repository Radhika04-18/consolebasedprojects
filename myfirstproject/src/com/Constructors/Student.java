package com.Constructors;


public class Student {
	int sid;
	String name;
	int age;
	Student(){
		System.out.println("no arg constructors");
		sid=100;
		name="raji";
		age=22;
		
	}
 public static void main(String[]args) {
	 System.out.println("main method started");
	 Student s1=new Student();
	 s1.Studentinfo();
 }
 void Studentinfo() {
	 System.out.println("sid:"+sid);
	 System.out.println("name:"+name);
	 System.out.println("age:"+age);
	 
 }
 


}
