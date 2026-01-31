package com.string_handling;

public class Words_reverse {

	public static void main(String[] args) {
		String s="i love java";
		String[] arr=s.split(" ");
		String str="";
		StringBuffer sb=new StringBuffer();
		for(String a:arr) {
			sb.append(a);
			str+=sb.reverse()+" ";
			sb=new StringBuffer();
			
		}
		System.out.print(str+" ");
		
	}

}
