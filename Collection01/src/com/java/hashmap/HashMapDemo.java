package com.java.hashmap;

import java.util.HashMap;

public class HashMapDemo { 
		public static void main(String[] args) {
				HashMap<Object, Object>  hashMap = new HashMap<Object, Object>();
				hashMap.put("a", 1);
				hashMap.put("b", 2);
				hashMap.put("a", 3);
				hashMap.put(new String("a"), 4);
				hashMap.put(new Example(1, 2), 1);
				hashMap.put(new Example(1, 2), 1);
				System.out.println(hashMap);
		}
}
