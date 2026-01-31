package com.arrays;

public class Spiral_pattern {
	public static void main(String[] args) {
		int[][] arr = new int[5][5];
		int n = arr.length;
		int top = 0;
		int right = n - 1;
		int bottom = n - 1;
		int left = 0;
		int num = 1;
		while (num <= n * n) {
			for (int i = left; i <= right; i++) {
				arr[top][i] = num++;
			}
			top++;
			for(int i=top;i<=bottom;i++) {
				arr[i][right]=num++;
			}
			right--;
			for(int i=right;i>=left;i--) {
				arr[bottom][i]=num++;
			}
			bottom--;
			for(int i=bottom;i>=top;i--) {
				arr[i][left]=num++;
			}
			left++;
	}
//			for(int i=left;i<=right;i++) {
//				arr[left][i]=num++;
//			}
			for (int i = 0; i < arr.length; i++) {
				for (int j = 0; j < arr.length; j++) {
					System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}
		}
}

