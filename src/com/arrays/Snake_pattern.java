package com.arrays;

public class Snake_pattern {

	public static void main(String[] args) {
		int arr[][]=new int[5][5];
		int count=1;
		for(int i=0;i<arr.length;i++) {
			if(i%2==0) {
				for(int j=0;j<arr[i].length;j++) {
					arr[i][j]=count++;
				}
			}
			else {
				for(int k=arr[i].length-1;k>=0;k--) {
					arr[i][k]=count++;
				}
			}
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}
