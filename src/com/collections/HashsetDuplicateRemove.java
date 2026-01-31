package com.collections;

import java.util.*;

public class HashsetDuplicateRemove {

	public static void main(String[] args) throws InterruptedException {
		List<Integer> li = new ArrayList<>();
		int []arr= {1,2,3};
		LinkedList<String> ll=new LinkedList<>();
		ll.add("hi");
		ll.add(null);
		ll.add("hello");
//		li.remove();
		System.out.println(ll);
		System.out.println(arr);
		li.add(1);
		li.add(2);
		li.add(1);
		li.add(3);
		li.add(2);
		li.add(5);
		li.add(5);
		li.add(3);
		li.add(7);
		li.add(8);
		li.add(8);
		li.add(8);

		Set<Integer> s=new HashSet<>();
		Set<Integer> fin=new HashSet<>(s);

		for(Integer i:li) {
			if(!s.add(i)) {
				fin.add(i);
			}
			
		}
		System.out.println(fin);
//		Iterator<Integer> i = li.iterator();
//		while (i.hasNext()) {
//			Integer n=i.next();
//			li.remove(i);
//		}
//		System.out.println(li);
	}

}
