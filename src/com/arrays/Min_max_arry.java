package com.arrays;

public class Min_max_arry {

	public static void main(String[] args) {
		int[][] arr= {{2,1,3},{4,5,6},{7,10,9}};
		int min=arr[0][0];
		int max=arr[0][0];
		for(int i=0;i<arr.length;i++) {	
			for(int j=0;j<arr.length;j++) {
				if(arr[i][j]<min) {
					min=arr[i][j];
				}
				else if(arr[i][j]>max){
					max=arr[i][j];
				}
			}
		}
		System.out.println(min);
		System.out.println(max);
	}

}
