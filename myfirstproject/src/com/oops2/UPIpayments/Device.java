package com.oops2.UPIpayments;

public class Device {

    private String brand;
    private double price;
    public Device(String brand,double price) {
    	this.brand=brand;
    	this.price=price;
    }
    public void setbrand(String brand) {
    	this.brand=brand;
    }
    public String getString() {
    	return brand;
    }
    public void setprice(double price) {
    	this.price=price;
    }
    public double getprice() {
    	return price;
    }
    
    public void displaydetails() {
    	System.out.println("brand:"+brand);
    	System.out.println("price:"+price);
    }
}
class Mobile extends Device{
	String camera;
	String battery;
	void make() {
		System.out.println("mobile is making a call");
	}
	void takephoto() {
		System.out.println("mobile is taking a photo");
		
	}
	public void display() {
		System.out.println("mobile details");
		super.displaydetails();
		System.out.println("camera:"+camera);
		System.out.println("battery:"+battery);
	}
}


    	
   








