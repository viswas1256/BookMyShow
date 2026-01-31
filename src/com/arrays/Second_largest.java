package com.arrays;

public class Second_largest {

	public static void main(String[] args) {
		int[] arr = { 13, 12, 6, 19, 17, 15 };
		int min = arr[0];
		int max = arr[0];
		int smax = arr[0];
		int smin = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];

			} else if (arr[i] < min) {
				min = arr[i];
			}
		}
		for (int j = 0; j < arr.length; j++) {
			if (arr[j] > smax && arr[j] < max) {
				smax = arr[j];

			} else if (arr[j] < smin && arr[j] > min) {
				smin = arr[j];
			}

		}
		System.out.println("second high : " + smax);
		System.out.println("second min : " + smin);
	}

}
