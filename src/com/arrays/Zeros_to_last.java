package com.arrays;

public class Zeros_to_last {

	public static void main(String[] args) {
		int arr[] = { 1,0, 2,10, 5, 2, 10, 4,0,0, 8, 0 };
		int n = arr.length;
		int j = 0;
		for (int i = 0; i < n; i++) {
			if (arr[i] != 0) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j++;
			}

		}

		for (int a : arr) {
			System.out.print(a + " ");
		}
	}

}
