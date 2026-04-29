package collection;

import java.util.LinkedList;

public class Test04_LinkedList {

	public static void main(String[] args) {
		LinkedList<Object> ld = new LinkedList<Object>();
		System.out.println(ld.size());
		System.out.println(ld.toString());
		ld.add(5);
		ld.add('a');
		ld.add("Deep");
		ld.add(null);
		System.out.println(ld.size());
		System.out.println(ld);
		
		System.out.println(ld.get(3));
		System.out.println(ld.isEmpty());
		ld.addFirst(5);
		System.out.println(ld);
	}
}
