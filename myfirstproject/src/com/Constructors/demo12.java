package com.Constructors;
class Student4{
	int id;
	String name;
	Student4(int id, String name){
		this.id=id;
		this.name=name;
	}
	Student4(Student4 s){
		this.id=s.id;
		this.name=s.name;
	}
	void display(){
		System.out.println("id:"+id);
		System.out.println("name:"+name);
	
	}


public class demo12 {
		public static void main(String[]args) {
			System.out.println("main method started");
			Student4 s1=new Student4(10,"radhi");
			Student4 s2=new Student4(s1);
			s1.display();
			s2.display();
			
		}
	}

}
