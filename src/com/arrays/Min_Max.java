package com.arrays;

public class Min_Max {

	public static void main(String[] args) {
		int[] arr = { 10, 20, 40, 30,-60,10,-5 };
		int min = arr[0];
		int max = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			} else if (arr[i]>max) {
				max = arr[i];
			}
		}
		for(int num:arr) {
			if (num < min) {
				min = num;
			} else if (num>max) {
				max = num;
			} 
		}
		System.out.println("minimum :"+min);
		System.out.println("maximum :"+max);

	}

}
