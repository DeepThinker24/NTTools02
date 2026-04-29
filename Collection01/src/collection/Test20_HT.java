package collection;

import java.util.Hashtable;

public class Test20_HT {
	public static void main(String[] args) {
		Hashtable<Object, Object> ht = new Hashtable<Object, Object>();
		System.out.println(ht.size());
		System.out.println(ht);
		System.out.println();
		
		System.out.println(ht.put("a", 56));
		System.out.println(ht.put("a", 57));
		System.out.println(ht.put("a", "Deepak"));
		ht.put("c", 58);
		ht.put(97, 59);
		ht.put(98, 60);
		ht.put(99, 61);
		ht.put(95, 61);
		System.out.println(ht.size());
		System.out.println(ht);
		System.out.println();
	}
}
