package com.EXceptions;


import java.util.InputMismatchException;
import java.util.Scanner;

public class Exceptionallblocks {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		try {
			int totalstudent=0;
			int count=0;
			int avarage=totalstudent/count;
			System.out.println("Avarage="+avarage);
		}catch(ArithmeticException e) {
			System.out.println("dont divide by 0");
		}
			try {
				System.out.println("enter a number");
				int number=sc.nextInt();
				System.out.println("Number="+number);
			}catch(InputMismatchException e) {
				System.out.println("please enter a number");
			}
			try {
				int[]a= {10,20,30};
				System.out.println(a[4]);
			}catch(ArrayIndexOutOfBoundsException e) {
				System.out.println("invalid array index");
			}
			try {
				String name="Radhila";
				System.out.println("name.charAt(10");
			}catch(StringIndexOutOfBoundsException e) {
				System.out.println("invalid position of string");
			}
			try {
				String name=null;
				System.out.println(name.length());
			}catch(Exception e) {
				System.out.println("null point exception");
			}
	}
}
