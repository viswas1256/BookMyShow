package com.arrays;

public class Graph_count {

	public static void main(String[] args) {
		int[] arr = { 7, 6, 5, 6, 7 };
		int i = 0;
		int max = Integer.MIN_VALUE;
		while (i < arr.length) {
			int count = 1;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] < arr[j]) {
					count++;
				} else 
					break;
			}
			for (int k = i - 1; k >= 0; k--) {
				if (arr[i] < arr[k]) {
					count++;
				} else
					break;
			}
			if (max < arr[i] * count) {
				max = arr[i] * count;
			}
			i++;

		}
		System.out.println(max);
	}

}
