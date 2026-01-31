package com.javaintro;

public class Types { 
    float amount =1000;
	float exchangerate=0.0123f;
	double d=exchangerate;
	double result;

	public static void main(String[] args) {
		Types obj =new Types();
		obj.result=obj.amount*obj.d;
		System.out.println(obj.result);
		  
	}

}
