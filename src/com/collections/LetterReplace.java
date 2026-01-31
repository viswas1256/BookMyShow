package com.collections;

import java.util.ArrayList;
import java.util.List;

public class LetterReplace {

	public static void main(String[] args) {
		List<String> l1 = new ArrayList<>();
		l1.add("sivaji");
		l1.add("sivaji");
		l1.add("viswas");
		l1.add("harsha");
		l1.add("sidha");
		int count = 0;
//		for(int i=0;i<l1.size();i++) {
//			if(l1.get(i).startsWith("s")) {
//				l1.remove(i);
//				l1.add(i, "prashanth");
//			}
//		}
		for (String s : l1) {
			if (s.startsWith("s")) {
				System.out.println("hi");
				l1.remove(count);
				System.out.println("hello");
				l1.set(count, "prashanth");
			}
			count++;
		}
		System.out.println(l1);
	}

}
