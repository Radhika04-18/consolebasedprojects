package com.Constructors;
class Employee{
	int eid;
	String name;
	Employee(){
		System.out.println("no arg constructor called");
	
	}
	Employee(Employee emp){
		this.eid=emp.eid;
		this.name=emp.name;
	}
	void show() {
		System.out.println("Eid:"+eid);
		System.out.println("Name:"+name);
	}
}

public class Copy {
	public static void main(String[]args) {
		System.out.println("main method started");
		Employee emp1=new Employee();
		emp1.eid=100;
		emp1.name="raji";
		


		Employee emp2= new Employee(emp1);
		emp2.show();
		emp1.show();
	}
}

