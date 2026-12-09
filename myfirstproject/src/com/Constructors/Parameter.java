package com.Constructors;

public class Parameter {
	int age;
	String name;
	String branch;
	String college;
	Parameter(int age,String name,String branch,String college){
		System.out.println("parameterized constructor");
		this.age=age;
		this.name=name;
		this.branch=branch;
		this.college=college;
	}
	public static void main(String[]args) {
		System.out.println("main method stared");
		Parameter p1=new Parameter(22,"shiri","cse","petw");
		p1.rose();
	}
	void rose() {
		System.out.println("age:"+age);
		System.out.println("name:"+name);
		System.out.println("branch:"+branch);
		System.out.println("college:"+college);
		
	}
	

}
