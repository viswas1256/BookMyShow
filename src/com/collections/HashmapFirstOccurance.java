package com.collections;
import java.util.*;
import java.util.Map.Entry;
public class HashmapFirstOccurance {

	public static void main(String[] args) {
		String s="programming";
		String[] s1=s.split("");
		Map<String,Integer> map=new HashMap<>();
		for(String c:s1) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}
			else {
				map.put(c, 1);
			}
		}
		Set<Entry<String,Integer>> e=map.entrySet();
		for(Entry<String,Integer> e1:e) {
			if(e1.getValue()>1) {
				System.out.println("first occurance : " +e1.getKey());
				break;
			}
		}
	}

}
