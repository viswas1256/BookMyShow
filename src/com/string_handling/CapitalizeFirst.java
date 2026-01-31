package com.string_handling;

import java.util.Arrays;
import java.util.List;

public class CapitalizeFirst {

	public static void main(String[] args) {
		String s="java is simple";
		List<String> li=Arrays.asList(s.split(" "));
		for(String w:li) {
			String a=w.substring(0,1).toUpperCase();
			System.out.print(a+w.substring(1)+" ");
		}

	}

}
