package com.javaintro;

public class Arm_strong {
	static int n = 0;
	static int count=0;

	static void display() {
		while (n != 0) {
			n=n/10;
			count++;
		}
	}

	public static void main(String[] args) {
		int num=1634;
		n=num;
		int original=num;
		int temp=0;
		int sum=0;
		display();
		while(num!=0) {
			int power=1;
			temp=num%10;
			for(int i=0;i<count;i++) {
				power=temp*power;
			}
			sum+=power;
			num=num/10;
		}
		if(sum==original) {
			System.out.println("armstrong");
		}
		else {
			System.out.println("not armstrong");
		}

	}

}
