package com.arrays;

import java.util.Arrays;

public class range2dMatrix {
	public class FindingElementsInRange {
		static int checkingRange(int low,int high,int [][]arr) {
			int val=0;
			for(int[] i:arr) {
				for(int j:i) {
					if(j>low && j<high) {
						val=1;
						return val;
					}
				}
			}
			return val;	
		}

	public static void main(String[] args) {
		int [][]arr= {{1,2},{2,10},{8,9},{1,3}};
		int []arr1=new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			Arrays.sort(arr[0]);
			arr1[i]=checkingRange(arr[i][0],arr[i][1],arr);
		}
		System.out.println(Arrays.toString(arr1));
	}

}
}
