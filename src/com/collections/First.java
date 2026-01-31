package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class First {

	public static void main(String[] args) {
		Collection<String> s = new ArrayList<>();
		s.add("hello");
		s.add("hi");
		s.add("welcome");

		Collection<String> s1 = new ArrayList<>();
		s1.add("hello1");
		s1.add("hi1");
		s1.add("welcome1");
		Collection<String> s2 = new ArrayList<>();
		s2.addAll(s);
		s2.addAll(s1);
		s1.remove("hello");
		System.out.println(s2);
		System.out.println(s2.containsAll(s));

	}

}
