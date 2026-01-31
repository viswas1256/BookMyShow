package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDuplicatesRemove {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList<>();
		List<Integer> lis=new ArrayList<>();
		li.add(1);
		li.add(1);
		li.add(2);
		li.add(3);
		li.add(4);
		li.add(4);
		for(int i:li) {
			int cout=Collections.frequency(li, i);
			if(cout>1 && lis.contains(i)==false) {
				lis.add(i);
				System.out.println(i);
			}
		}
		
//		System.out.println(Collections.frequency(li, 1));
//		for(int i=0;i<li.size();i++) {
//			boolean flag=true;
//			for(int j=0;j<i;j++ ) {
//				if(li.get(i)==li.get(j)) {
//					flag=false;
//					break;
//				}
//			}
//			if(!flag) {
//				System.out.println(li.get(i));
//			}
//		}
	}

}
