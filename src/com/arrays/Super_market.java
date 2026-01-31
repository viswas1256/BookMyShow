package com.arrays;

import java.util.Arrays;

public class Super_market {

	public static void main(String[] args) {
		String[]products= {"Banana","Grapes","Mango","Apples","Oranges"};
		int[]quantity= {2,1,5,3,2};
		double[]price= {60.5,150.0,25.0,40.0,85.0};
		double lowest_price=price[0]*quantity[0];
		double totp=0;
		double highest_price=price[0]*quantity[0];
		String lowest_product=products[0];
		String highest_products=products[0];
		
		for(int i=0;i<price.length;i++) {
			totp+=price[i]*quantity[i];
			if(lowest_price>price[i]*quantity[i]) {
				lowest_price=price[i]*quantity[i];
				lowest_product=products[i];
				
			}
			else {
				highest_price=price[i]*quantity[i];
				highest_products=products[i];
			}
		}
		System.out.println(highest_price+" "+highest_products);
		System.out.println(lowest_price+" "+lowest_product);
	}

}
