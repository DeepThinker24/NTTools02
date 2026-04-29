package collection;

import java.util.LinkedHashMap;

public class Test17_LHM {

	public static void main(String[] args) {
		LinkedHashMap<Object, Object> hm = new LinkedHashMap<>();
		System.out.println(hm.size());
		System.out.println(hm);
		System.out.println();
		
		System.out.println(hm.put("a", 1));		System.out.println("\t"+hm);
		System.out.println(hm.put("b", 2));		System.out.println("\t"+hm);
		System.out.println(hm.put(97, 3));		System.out.println("\t"+hm);
		System.out.println(hm.put(98, 4));		System.out.println("\t"+hm);
		System.out.println(hm.put(true, 5));		System.out.println("\t"+hm);
		System.out.println(hm.put(6.7, 6));		System.out.println("\t"+hm);
		System.out.println(hm.put('p', 7));		System.out.println("\t"+hm);
		System.out.println(hm.put(null, 8));		System.out.println("\t"+hm);
		System.out.println(hm.put(0, 9));		System.out.println("\t"+hm);
		System.out.println(hm.put(99, 10));		System.out.println("\t"+hm);
		System.out.println(hm.put('c', 11));		System.out.println("\t"+hm);
		System.out.println(hm.put("a", 12));		System.out.println("\t"+hm);
		System.out.println(hm.put(97, 13));		System.out.println("\t"+hm);
		System.out.println(hm.put(null, 14));		System.out.println("\t"+hm);
		System.out.println(hm.put(new String("a"), 15));		System.out.println("\t"+hm);
		System.out.println(hm.put(new Integer(97), 16));		System.out.println("\t"+hm);
		System.out.println();
		/*		*/
		System.out.println(hm.size());
		System.out.println(hm);
		
	}
}
