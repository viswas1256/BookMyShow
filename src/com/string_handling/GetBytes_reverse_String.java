package com.string_handling;

public class GetBytes_reverse_String {

	public static void main(String[] args) {
		String s="java ";
		byte b[]=s.getBytes();
		int left=0;
		int right=s.length()-1;
		for(int i=0;i<b.length;i++) {
			if(left<right) {
				byte temp=b[left];
				b[left]=b[right];
				b[right]=temp;
				left++;
				right--;
			}
		}
		for(byte a:b) {
			System.out.print((char)a);
		}
	}

}
