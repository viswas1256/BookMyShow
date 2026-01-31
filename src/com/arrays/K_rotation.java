package com.arrays;

public class K_rotation {
	static int[] arr = { 1, 2, 3, 4, 5,6,7 };
	static int n = arr.length;
	static int k = 3;

	static void reverse(int start, int end) {
		k = k % n;
		while(start<end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
		
	}

	public static void main(String[] args) {
		reverse(0, n - 1);
		reverse(0, k - 1);
		reverse(k, n - 1);
		for(int a:arr) {
			System.out.print(a+" ");
		}
	}

}
