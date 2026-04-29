package collection;

import java.util.ArrayList;

public class Test03_ArrayList {
	public static void main(String[] args) {
		ArrayList<Object> a1 = new ArrayList<Object>();
		System.out.println(a1.size());
		System.out.println(a1.toString());
		a1.add(5);
		a1.add("Dk");
		a1.add(null);
		a1.add(null);
		a1.add('a');
		a1.add('a');
		a1.add('a');
		a1.add(new Ex(2,3));
		a1.add(new Sa(8,9));
		a1.add(9);
		a1.add(6);
		a1.add(9);
		a1.add(9); 
		a1.add(true);
		a1.add(new Ex(5, 6));
		a1.add(new Sa(7, 8));
		/*
		System.out.println(a1.size());
		System.out.println(a1);
		
		System.out.println(a1.get(3));
		System.out.println(a1.get(4));
		System.out.println(a1.get(1));
		System.out.println();
		
		System.out.println(a1.contains("Dk"));
		System.out.println(a1.contains(null));
		System.out.println(a1.contains(new Sa(8,9)));
		boolean contains = a1.contains(new Sa(8,9).equals(new Sa(8,9)));
		
		boolean contains2 = a1.contains(new Ex(2,3).equals(new Ex(2,3)));//because true is added in arrayList.
		*/
		System.out.println(a1.indexOf(9));
		System.out.println();
		System.out.println(a1.lastIndexOf(9));
		System.out.println(a1.indexOf(true));
		System.out.println(a1.indexOf(null));
		System.out.println(a1.indexOf(new String("Dk")));
		System.out.println(a1.contains(new String("Dk")));
		System.out.println(a1.contains(new Ex(5, 6)));
		System.out.println(a1.contains(new Sa(7, 8)));
		System.out.println(a1.lastIndexOf(new Sa(7,8)));
		System.out.println(a1.contains(true));
		System.out.println(a1);
		for(int i=0;i<a1.size();i++) {
			a1.remove((Character)'a');
		}
		System.out.println(a1);
		a1.set(1, "Deepak");
		System.out.println(a1);
	}
}
