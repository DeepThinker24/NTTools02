package collection;

import java.util.HashSet;

public class Test11_HashSet {
	public static void main(String[] args) {
		HashSet<Object> hs = new HashSet<Object>();
		System.out.println(hs.size());
		System.out.println(hs);
		System.out.println();
		
		System.out.println(hs.add("a"));
		System.out.println(hs.size());
		System.out.println(hs);
		System.out.println();
		
		System.out.println(hs.add("b"));
		System.out.println(hs.add(4));
		System.out.println(hs.add(4.5));
		System.out.println(hs.add(4));
		System.out.println(hs.add(null));
		System.out.println(hs.add('c'));
		System.out.println(hs.add(true));
		System.out.println(hs.add(null));
		System.out.println(hs.size());
		System.out.println(hs);
		System.out.println();
		
		System.out.println(hs.add(new Ex(5,6)));
		System.out.println(hs.add(new Sa(8,9)));
		System.out.println();
		System.out.println(hs.add(new Ex(5,6)));
		System.out.println(hs.add(new Sa(8,9)));
		System.out.println(hs.add("a"));
		System.out.println(hs.add(new String("a")));
		System.out.println(hs.size());
		System.out.println(hs);
	}
}
