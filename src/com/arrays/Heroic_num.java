package com.arrays;

public class Heroic_num {

	public static void main(String[] args) {
		int[] arr = { 35, 13, 1, 2,15, 26, 13, 17, 18, 2 };
		int i=0;
		while(i<arr.length) {
			boolean flag=true;
			for(int j=i+1;j<arr.length-1;j++) {
				if(arr[i]<arr[j]) {
					flag=false;
					i=j;
					break;
				}
			}
			if(flag) {
				System.out.print(arr[i]+" ");
			}
		}
		
	}
}