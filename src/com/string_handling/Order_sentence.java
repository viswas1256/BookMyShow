package com.string_handling;

public class Order_sentence {

	public static void main(String[] args) {
		String sen="am2 I1 to4 going3 town6 home5";
		String[]str=sen.split(" ");
		String[] fin=new String[str.length];
		for(String s:str) {
			for(int i=0;i<s.length();i++) {
				char c=s.charAt(i);
				if(Character.isDigit(c)) {
					int place=Character.getNumericValue(c)-1;
					fin[place]=s.replaceAll("\\d","");
				}
			}
			
		}
		for(String v:fin) {
			System.out.print(v+" ");
		}
	}

}
