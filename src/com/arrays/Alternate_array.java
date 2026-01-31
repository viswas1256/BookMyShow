package com.arrays;

public class Alternate_array {

	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50};
//		int arr1[]=new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
//				while(j)
				arr[0]=arr[i]+arr[j];
			}
		}

	}

}
