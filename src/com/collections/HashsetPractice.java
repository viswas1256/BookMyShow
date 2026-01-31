package com.collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class HashsetPractice {

	public static void main(String[] args) {
		Set<String> hs=new HashSet<>();
		hs.add("FB");
		hs.add("Ea");
		hs.add("ty");        
//		hs.add(11,"hi");
		  List<String> list = new ArrayList<>(hs);

	        // Access by index
	        System.out.println("Index 0: " + list.get(0));
	        System.out.println("Index 1: " + list.get(1));
	        System.out.println("Index 2: " + list.get(2));
	}

}
