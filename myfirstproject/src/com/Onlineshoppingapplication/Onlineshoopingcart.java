package com.Onlineshoppingapplication;

public class Onlineshoopingcart {
	public static void main(String[]args) {
		String[]products= {"laptop","mobile","headphones","keyboard","mouse"};
		double[]prices= {4500,15000,800,600,300};
		double total=0;
		double highest=prices[0];
		double lowest=prices[0];
		int maxIndex=0;
		int minIndex=0;
   for(int i=0;i<prices.length; i++) {
	   total=total+prices[i];
	   if(prices[i]>highest) {
		   highest=prices[i];
		   maxIndex=i;
	   }
	   if(prices[i]<lowest) {
		   lowest=prices[i];
		   minIndex=i;
	   }
   }
   System.out.println("total bill amount :Rs"+total);
   System.out.println("highest prices product:"+products[maxIndex]+"- Rs."+highest);
   System.out.println("lowest prices product:"+products[minIndex]+"- Rs."+lowest);
   System.out.println("/n products costing more than RS.500:");
   for(int i=0; i<prices.length; i++) {
	   if(prices[i]>500) {
   System.out.println(products[i]+"-RS."+prices[i]) ;
	   }
   }
	}
}
	   
   
		   

   
	
