package com.arrays;

public class arr_number_freq {

	public static void main(String[] args) {
		int[] arr = { 4,4, 5, 4, 6, 5, 4, 7, 6 };
		for (int i = 0; i < arr.length; i++) {
			boolean flag = true;
			int count = 0;
			for (int k = 0; k < i; k++) {
				if (arr[i] == arr[k]) {
					flag = false;
					break;
				}
			}
			if (flag) {
				for (int j = i; j < arr.length; j++) {
					if (arr[i] == arr[j]) {
						count++;
					}

				}
				if (count >= 1) {
					System.out.println(arr[i]  + "-" + count);
				}
			}
		}
	}
}
