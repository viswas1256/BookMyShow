package com.javaintro;

public class TestCalculator {

   static  int resultt;
	
	void subtraction(int a,int b) {
		resultt=a-b;
		System.out.println("subtraction : "+resultt);
		//TestCalculator obj =new TestCalculator();
		multiplication(10);

	}
	void multiplication(int c) {
		resultt=resultt*c;
		System.out.println("multiplication : "+resultt);
		//TestCalculator obj =new TestCalculator();
		addition(10);


	}
	void addition(int d) {
		resultt=resultt+d;
		System.out.println("addition : "+resultt);
		//TestCalculator obj =new TestCalculator();	
		division(20);



	}
	void division(int e) {
		resultt= resultt/e;
		System.out.println("division : "+resultt);
	}

	public static void main(String[] args) {
	TestCalculator obj =new TestCalculator();
	obj.subtraction(50,20);
	//obj.multiplication(10);
	//obj.addition(10);
	//obj.division(20);
	}

}
