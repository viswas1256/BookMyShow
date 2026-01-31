package com.arrays;

public class Two_d_sort {

	public static void main(String[] args) {
		int[][] arr = { { 17, 19, 11 }, { 31, 23, 29 }, { 97, 51, 43 } };
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				for(int k=j+1;k<arr.length;k++) {
					if(arr[i][j]>arr[i][k]) {
						int temp=arr[i][k];
						arr[i][k]=arr[i][j];
						arr[i][j]=temp;
						
					}
				}
			}
		}
		for(int a[]:arr) {
			for(int b:a) {
				System.out.print(b+" ");
			}
			
		}

	}
}
