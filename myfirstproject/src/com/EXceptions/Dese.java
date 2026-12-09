package com.EXceptions;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Dese {
	public static void main(String[]args) throws IOException, Exception {
		FileInputStream fis=new FileInputStream ("Student.txt");
		ObjectInputStream ois=new ObjectInputStream (fis);
		Student s=(Student) ois.readObject();
		System.out.println(s.id);
		System.out.println(s.name);
	}
}
		
