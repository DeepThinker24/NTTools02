package collection;

import java.util.TreeMap;

public class Test19_TM {
	public static void main(String[] args) {
		TreeMap<Object, Object> tm = new TreeMap<Object, Object>();
		System.out.println(tm.size());
		System.out.println(tm);
		System.out.println();
		/*
		tm.put("c", 3);
		tm.put("a", 1);
		tm.put("b", 2);
		//tm.put(null, 5);
		//tm.put(null, 6);
		//tm.put(97, 9);
		tm.put("z", 89);
		tm.put("d", 76);
		*/
		
		tm.put(1, 20);
		tm.put(5, 87);
		tm.put(3, 99);
		tm.put(3, 76);
		tm.put(8, "a");
		tm.put(9, null);
		tm.put(4, null);
		System.out.println(tm.size());
		System.out.println(tm);
		System.out.println();
	}
}
