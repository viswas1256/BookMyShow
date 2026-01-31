package com.arrays;

public class Array_90_clockwise {
	public static void main(String[] args) {
		int[][] arr = { { 1, 2, 3 }, 
					    { 4, 5, 6 }, 
					    { 7, 8, 9 } };
		for (int i = 0; i < arr.length; i++) {
			for (int j = i; j <arr[i].length; j++) {
				int temp=arr[i][j];
				arr[i][j]=arr[j][i];
				arr[j][i]=temp;
			}
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<=i;j++) {
				int temp=arr[i][j];
				arr[i][j]=arr[i][arr.length-1];
				arr[i][arr.length-1]=temp;
				break;
				
			}
		}
		

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				System.out.print(arr[i][j]+ " ");
			}
			System.out.println();
		}
	}
}
