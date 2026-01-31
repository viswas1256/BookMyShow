package com.arrays;

public class Unique_elements {

	public static void main(String[] args) {
		int[] arr = { 1,6,7, 1, 2, 3, 3, 4, 5 };
		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			for (int j = i+1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count+=1;

				}
			}
			if(count==0) {
				System.out.print(arr[i]+" ");
			}
		}
	}

}
