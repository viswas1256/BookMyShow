package com.collections;
import java.util.*;
public class LinkedlistChange {

	public static void main(String[] args) {
		LinkedList<Integer> li=new LinkedList<>();
		li.add(1);
		li.add(2);
		li.add(3);
		li.add(4);
		li.add(5);
		li.add(6);
		int s=li.size();
		int temp=li.get(0);
		li.set(0,li.get(s-1));
		li.set(s-1,temp);
		System.out.println(li);
	}

}
