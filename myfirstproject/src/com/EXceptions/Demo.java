package com.EXceptions;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student implements Serializable{
	int id=100;
	String name="Radhika";
}
	

public class Demo {
	public static void main(String[]aergs) throws IOException {
		System.out.println("main method started");
		Student s=new Student();
		FileOutputStream fos= new 	FileOutputStream("C:\\Users\\kradh\\OneDrive\\Documents\\Custom Office Templates//Student");
		ObjectOutputStream oos= new ObjectOutputStream (fos);
		oos.writeObject(s);
		oos.close();
		fos.close();
		System.out.println("Serialization complete");
	}
}




	

