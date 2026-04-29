package collection;

import java.util.TreeSet;

public class Test15_TreeSet {
	public static void main(String[] args) {
		TreeSet<Object> ts = new TreeSet<Object>();
		System.out.println(ts.size());
		System.out.println(ts);
		System.out.println(ts.add(8));
		System.out.println(ts.add(2));
		System.out.println(ts.size());
		System.out.println(ts);
		System.out.println();
		System.out.println(ts.add(8));
		System.out.println(ts.add(9));
		System.out.println(ts.add(5));
		System.out.println(ts.add((int)'a'));
		System.out.println(ts);
		System.out.println();
		
		TreeSet<String> t2= new TreeSet<String>();
		System.out.println(t2.add("A"));
		System.out.println(t2.add("B"));
		System.out.println(t2.add("C"));
		System.out.println(t2.add("D"));
		System.out.println(t2.size());
		System.out.println(t2.ceiling("E"));
		System.out.println(t2);
		System.out.println();
		//System.out.println(t2.contains("A"));
		
		TreeSet<Integer> t3 = new TreeSet<Integer>();
		System.out.println(t3.add(10));
		System.out.println(t3.add(20));
		System.out.println(t3.add(30));
		System.out.println(t3.add(40));
		System.out.println(t3.add(50));
		System.out.println(t3.add(60));
		System.out.println(t3);
		System.out.println(t3.ceiling(51));
		System.out.println(t3.floor(51));
		
		TreeSet<Ex> t4 = new TreeSet<Ex>();
		//System.out.println(t4.add(new Ex(5, 6)));
		System.out.println(t4.size());
		
		TreeSet<Sa> t5 = new TreeSet<Sa>();
		System.out.println(t5.add(new Sa(5, 9)));
	}
}
