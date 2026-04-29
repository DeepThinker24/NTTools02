package collection;

import java.util.LinkedList;

public class Test07_LinkedList {
	public static void main(String[] args) {
		LinkedList<Object> l1=new LinkedList<Object>();
		System.out.println(l1.size());
		System.out.println(l1);
		System.out.println();
		
		l1.add(7);
		l1.add('a');
		l1.add(null);
		l1.add("Deep");
		l1.add(8);
		l1.add(7);
		l1.add(null);
		l1.add(null);
		l1.add(new Ex(5,6));
		l1.add(new Sa(6, 7));
		System.out.println(l1.size());
		System.out.println(l1);
		System.out.println();
		
		System.out.println(l1.contains(7));
		System.out.println(l1.contains(null));
		System.out.println(l1.contains(6));
		System.out.println(l1.contains(new Ex(5,6)));
		System.out.println(l1.contains(new Sa(6, 7)));
		System.out.println();
		
		System.out.println(l1.indexOf("Deep"));
		System.out.println(l1.indexOf(null));
		System.out.println();
		
		System.out.println(l1.get(2));
		System.out.println(l1.get(5));
		System.out.println();
		
		l1.set(2, 7);
		l1.set(5, 11);
		System.out.println(l1.get(2));
		System.out.println(l1.get(5));
		System.out.println();
		
		System.out.println(l1);
		l1.remove(null);
		System.out.println(l1);
		System.out.println();
		
		System.out.println(l1);
		l1.add(1, "Sonu");
		System.out.println(l1);
		
		System.out.println(l1.contains("Sonu"));
		
	}
}
