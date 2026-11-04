package myfirstproject;
import java.util.Scanner;

public class Testdemo1 {
	 void main(String[]args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number:");
		float a1=sc.nextFloat();
		System.out.println("Enter second number:");
		double a2=sc.nextDouble();
		double sum = addition(a1,a2);
		System.out.println("sum of two numbers are:"+sum);
		int a=10;
		int b=20;
		System.out.println("Addition is:"+(a+b));
		System.out.println("Adddition is :"+a+b);
		System.out.println("subtraction is:"+b-a);
		System.out.println("Subtraction is:"+(b-a);
		int x=99;
		int y=4;
		System.out.println("Division is quotient:"+ x/y);
		
		
	}
	 double addition(float a, double b) {
		double sum=a+b;
		return sum;
	}
}
		
		
		
		
