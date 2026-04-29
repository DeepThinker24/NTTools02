package collection;

import java.util.LinkedHashSet;

public class Test12_LinkedHashSet {
	public static void main(String[] args) {
		LinkedHashSet<Object> lhs=new LinkedHashSet<Object>();
		System.out.println(lhs.size());
		System.out.println(lhs);
		System.out.println();
		
		System.out.println(lhs.add("a"));
		System.out.println(lhs.add(null));
		System.out.println(lhs.add('o'));
		System.out.println(lhs.add(7));
		System.out.println(lhs.add(5.5));
		System.out.println(lhs.add(null));
		System.out.println(lhs.add("a"));
		System.out.println(lhs.size());
		System.out.println(lhs);
		System.out.println();
		
		System.out.println(lhs.add(new Ex(5, 6)));
		System.out.println(lhs.add(new Sa(7, 8)));
		System.out.println(lhs.add(new Ex(5, 6)));
		System.out.println(lhs.add(new Sa(7,8)));
		System.out.println(lhs.add(77));
		System.out.println(lhs.add(7));
		System.out.println(lhs.add(34));
		System.out.println();
		System.out.println(lhs.size());
		System.out.println(lhs);
	}
}
