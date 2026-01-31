package com.arrays;

public class Sum_array {

	public static void main(String[] args) {
		int[][] arr= {{1,2,3},{4,5,6},{7,8,9}};
		int row=0;
		int col=0;
		for(int i=0;i<arr.length;i++) {
			row=0;
			col=0;
			for(int j=0;j<arr.length;j++) {
				row+=arr[i][j];
				col+=arr[j][i];
			}
			System.out.println(" row "+i+" sum is "+row);
			System.out.println("----------------------");
			System.out.println(" col "+i+" sum is "+col);
		}
	}

}
