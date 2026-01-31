package com.arrays;

public class Missing_ele_array {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 4, 4, 5, 9 };
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					System.out.println("repeated elements are: " + arr[i]);
					break;
				}
			}
		}
		System.out.println("missing elemets are :");
		for (int i = 0; i < arr.length - 1; i++) {
			int dif = arr[i + 1] - arr[i];
			if (dif > 1) {
				for (int j = 1; j < dif; j++) {
					System.out.print((arr[i] + j) + " ");
				}
			}
		}

	}
}
