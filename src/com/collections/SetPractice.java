package com.collections;
import java.util.*;

public class SetPractice {

	public static void main(String[] args) {
		Set<Integer> s=new HashSet<>();
		s.add(10);
		s.add(20);
		s.add(30);
		System.out.println(s);
		System.out.println(s.hashCode());
	}

}
