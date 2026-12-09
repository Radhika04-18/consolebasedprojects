package com.checkedexceptions;

import java.io.File;
import java.io.IOException;

public class Demo {
	public static void main(String[]args) throws IOException {
		System.out.println("main method started");
		File f=new File("C:\\Users\\kradh\\Downloads\\Job portal.txt");
		try {
		boolean status=f.createNewFile();
		if(status)
			System.out.println("file has been created successfully");
		else
			System.out.println("something wentwrong");
		}catch(IOException e) {
			e.printStackTrace();
		}
			
	}

}
