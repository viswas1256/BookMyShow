package com.arrays;

public class Sum_of_arr {

	public static void main(String[] args) {
		int [] a= {1,2,3,4};
		int []b= {1,2,3,4};
		int []c=new int[a.length];
		
		for(int i=0;i<a.length;i++) {
			c[i]=a[i]+b[i];
			System.out.print(c[i]+" ");

		}
		
	}

}
