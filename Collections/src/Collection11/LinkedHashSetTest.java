package Collection11;

import java.util.LinkedHashSet;

public class LinkedHashSetTest {
	public static void main(String[] args) {
		LinkedHashSet<Object> hs = new LinkedHashSet<>();
		System.out.println(hs.size());
		System.out.println(hs);
		System.out.println("=================");
		
		hs.add("a");
		hs.add('b');
		hs.add(6);
		hs.add("Deepak");
		hs.add("Rahul");
		hs.add(9);
		hs.add(4.5);
		hs.add(5.6f);
		hs.add('u');
		hs.add(89);
		hs.add(65.56);
		hs.add(98.6);
		hs.add(25.65);
		System.out.println(hs.size());
		System.out.println(hs);
		System.out.println("=================");
		System.out.println();
		
		System.out.println(hs.contains("Deepak"));
		System.out.println(hs.contains("Rahul"));
		System.out.println(hs.contains("Sonu"));
		System.out.println(hs.contains(65.56));
		System.out.println("=================");
		
		System.out.println(hs.getLast());
		System.out.println(hs.getFirst());
		System.out.println(hs.getClass());
		System.out.println(hs.hashCode());
		
	}
}
