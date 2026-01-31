package com.javaintro;
import java.math.BigInteger;
import java.math.BigDecimal;

public class Tests {
	String s="84848";
	BigInteger b1=new BigInteger("41173823334343433");
	BigInteger b2=new BigInteger("4676768464635474");
	BigDecimal b3 =new BigDecimal(17178168238273.0);
	

	
	public static void main(String[] args) {
		Tests obj =new Tests();
		System.out.println(obj.b1);
		System.out.println(obj.b2);
		System.out.println(obj.b3.add(obj.b3));
		System.out.println(obj.b1.subtract(obj.b2));
		System.out.println(obj.b1.multiply(obj.b2));
		System.out.println(obj.b1.divide(obj.b2));
		
	

	}

}
