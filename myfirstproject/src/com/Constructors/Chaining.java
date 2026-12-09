package com.Constructors;

public class Chaining {
	int age;
	String name;
	double salary;
	String company;
	String place;
	Chaining(){
		this(22,"raji");
		System.out.println("no arg constructor");
		
	}
	Chaining(int age,String name){
		System.out.println("2 arg constructor");
		this(age,name,100000.00);
	}
	Chaining(int age,String name,double salary){
		this(age,name,salary,"infosys");
		System.out.println("3 arg constructor");
	}
	Chaining(int age,String name,double salary,String company){
		this(age,name,salary,company,"hyderbad");
		System.out.println("4 arg constructor");
	}
	Chaining(int age,String name,double salary,String company,String place){
		this.age=age;
		this.name=name;
		this.salary=salary;
		this.company=company;
		this.place=place;
	}
	public static void main(String[]args) {
		System.out.println("main method started");
		Chaining c = new Chaining();
		c.show();
	}
	void show() {
		System.out.println("age:"+age);
		System.out.println("name:"+name);
		System.out.println("salary:"+salary);
		System.out.println("company:"+company);
		System.out.println("place:"+place);
	}

}
