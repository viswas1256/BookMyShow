package com.arrays;

public class Missing_elements {

	public static void main(String[] args) {
		int arr[] = { 1, 3, 4, 6, 8,12};
		int next=0;
		while(next<arr.length-1) {
			int current=arr[next];
			int nextnum=arr[next+1];
			for(int i=current+1;i<nextnum;i++) {
				System.out.println(i);
			}
			next++;
			
		}
	}
}
