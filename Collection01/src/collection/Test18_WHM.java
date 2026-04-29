package collection;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.WeakHashMap;

public class Test18_WHM {
	public static void main(String[] args) {
		HashMap< Object, Object> hm = new HashMap<>();
		hm.put(new String("a"), 5);
		hm.put(new Integer(97), 6);
		System.gc(); //requesting JVM to run garbage collector
		System.out.println(hm.size());
		System.out.println(hm);
		System.out.println();
		
		WeakHashMap<Object, Object> whm = new WeakHashMap<Object, Object>();
		whm.put(new String("a"), 7);
		whm.put(new Integer(97), 8);
		
		System.gc(); //requesting JVM to run garbage collector
		System.out.println(whm);
		System.out.println();
		
		whm.put("a", 1);
		whm.put(5, 2);
		whm.put(500, 3);  //not in the byte range [-128 to 127]

		System.gc(); //requesting JVM to run garbage collector
		System.out.println(whm);
		System.out.println();
		System.out.println(whm.size());
		System.out.println(whm);System.out.println();
		System.out.println();
		System.out.println();
		
		HashMap<Object, Object> 			hm1  = new HashMap<>();
		IdentityHashMap<Object, Object> 	ihm = new IdentityHashMap<>();
		
		hm1.put(new Integer(98), 8);
		hm1.put(new String("b"), 6);
		hm1.put(new Integer(97), 7);
		hm1.put(new String("a"), 5);
		hm1.put(new String("a"), 8);
		hm1.put(new Sa(5, 6), 9);
		System.out.println(hm1);
		System.out.println();

		ihm.put(new String("a"), 5);
		ihm.put(new Integer(98), 8);
		ihm.put(new String("b"), 6);
		ihm.put(new Integer(97), 7);
		ihm.put(new String("a"), 8);
		ihm.put(new Sa(5, 6), 9);
		
		System.out.println(ihm);
		System.out.println();
		System.out.println();
		
		EnumMap<LunchItem, Integer> em = new EnumMap<>(LunchItem.class);
		em.put(LunchItem.BIRYANI, 120);
		em.put(LunchItem.CHAPATHI, 70);
		em.put(LunchItem.PARATA, 70);
		em.put(LunchItem.RICE, 180);
		System.out.println(em);
		
		System.out.println(LunchItem.BIRYANI + " price is: " + em.get(LunchItem.BIRYANI));
		System.out.println(LunchItem.PARATA  + " price is: " + em.get(LunchItem.PARATA));
	}
}

enum LunchItem{
	RICE, BIRYANI, PARATA, CHAPATHI	
}