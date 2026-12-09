package com.Onlinelearning;
class user{
	String username;
	String password;
	user(String username,String password){
	
		this.username = username;
		this.password = password;
	}
	void login() {
		System.out.println(username+"logged in successfully");
		
	}
}
class Student extends user{
	Student(String username, String password){
		super(username,password);
	}
	void submitAssignment() {
		System.out.println(username+"student assignment submited");
	}
}
class Instructors extends user{
	Instructors(String username,String password){
		super(username,password);
	}
	void createcourse() {
		System.out.println(username+"create course");
		
	}
	
}
class Admin extends user{
	Admin(String username,String password){
	super(username,password);
	
}
	void manageusers() {
		System.out.println(username+"manageusers");
	}
}


public class Testdemo4 {
	public static void main(String[]args) {
		System.out.println("main method started");
		Student s1= new Student("Radhika","33333");
		Instructors i1= new Instructors("kalpana","4444");
		Admin a= new Admin("uday","4455");
		s1.submitAssignment();
		i1.createcourse();
		a.manageusers();
	}
}
		
		
		

