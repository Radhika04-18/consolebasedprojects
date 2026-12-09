package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Testdemo {
	
	public static void main(String[]args){
		Collection <String> c=new ArrayList<>();
		c.add("raji");
		c.add("shiri");
		c.add("uday");
		System.out.println(c);
		Collection<Integer> c1=new ArrayList<>();
		c1.add(100);
		c1.add(200);
		c1.add(300);
		c1.add(400);
		System.out.println(c1);
		Collection<String> student=new ArrayList<>();
		student.addAll(c);
		Collection<String> girls=new ArrayList<>();
		girls.add("hai");
		System.out.println(c.equals(girls));
		System.out.println(c.hashCode());
		Collection<Integer> c3=new ArrayList<>();
		for(String g:girls) {
			System.out.println(g);
		}
	}
}
		
	
