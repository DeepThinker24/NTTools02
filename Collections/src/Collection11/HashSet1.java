package Collection11;

import java.util.HashSet;

public class HashSet1 {
	public static void main(String[] args) {
		HashSet<Object> hs = new HashSet<>();
		System.out.println(hs.size());
		System.out.println(hs);
		System.out.println("=======================");
		System.out.println();
		
		hs.add("a");
		System.out.println(hs);
		hs.add("b");
		System.out.println(hs);
		hs.add("c");
		System.out.println(hs);
		hs.add(null);
		System.out.println(hs);
		hs.add(6);
		System.out.println(hs);
		hs.add(61);
		System.out.println(hs);
		hs.add(5);
		System.out.println(hs);
		hs.add('a');
		System.out.println(hs);
		hs.add("DK");
		System.out.println(hs);
		hs.add(89);
		System.out.println(hs);
		hs.add("h");
		System.out.println(hs);
		hs.add("l");
		System.out.println(hs);
		hs.add("o");
		System.out.println(hs);
		System.out.println("Size : "+hs.size());
		System.out.println("=======================");
		System.out.println();
		
		
	}
}
	