package com.collections;
import java.util.*;
public class CharAHashCount {

	public static void main(String[] args) {
		String s="aaabbfff";
		String[] c=s.split("");
		Map<String,Integer> map=new HashMap<>();
		for(String word:c) {
			if(map.containsKey(word)) {
				map.put(word, map.get(word)+1);
			}
			else {
				map.put(word, 1);
			}
		}
		System.out.println(map);
	}

}
