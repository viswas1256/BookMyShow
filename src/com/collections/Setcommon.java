package com.collections;
import java.util.*;
public class Setcommon {

	public static void main(String[] args) {
		HashSet<Integer> h1=new HashSet<>();
		HashSet<Integer> h2=new HashSet<>();
		h1.add(1);
		h1.add(3);
		h1.add(2);
		h1.add(5);
		h1.add(4);
		
		h2.add(1);
		h2.add(7);
		h2.add(8);
		h2.add(5);
		h2.add(4);
		for(Integer i:h1) {
			if(h2.contains(i)) {
				System.out.println(i);
			}
		}
	}

}
