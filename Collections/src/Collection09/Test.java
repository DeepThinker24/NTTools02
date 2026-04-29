package Collection09;

import java.util.LinkedList;

public class Test {
	public static void main(String[] args) {
		LinkedList<Object> l1=new LinkedList<Object>();
		l1.add(1);
		l1.add("a");
		l1.add("b");
		l1.add(null);
		l1.add(false);
		l1.add(new Ex(5,6));
		l1.add(new Sa(5,6));
		l1.add(10.5);
		l1.add('a');
		l1.add("deepak");
		l1.add(true);
		l1.add("b");
		l1.add(new Ex(6,5));
		l1.add(new Sa(16,15));
		
		System.out.println("Size = "+l1.size());
		System.out.println("Capacity = "+l1.toString());
		System.out.println();
		
		System.out.println("Is contain \"9\" in list??  "+ l1.contains(9));
		System.out.println("Is contain \"a\" in list??  "+ l1.contains(9));
		System.out.println("Is contain \"new(Ex(5,6))\" in list??  "+ l1.contains(new Ex(5,6)));
		System.out.println("Is contain \"new(Sa(5,6)\" in list??  "+ l1.contains(new Sa(5,6)));
		System.out.println();
		
		System.out.println("Location of \"a\" = "+l1.indexOf("a"));
		System.out.println("Location of \"1\" = "+l1.indexOf(1));
		System.out.println("Location of \"deepak\" = "+l1.indexOf("deepak"));
		System.out.println("Location of \"new Sa(5,6)\" = "+l1.indexOf(new Sa(5,6)));
		System.out.println("Location of \"a\" = "+l1.indexOf(new String("a")));
		System.out.println("Last Location of \"a\" = "+l1.lastIndexOf(new String("a")));
		System.out.println("Last Location of \"b\" = "+l1.lastIndexOf(new String("b")));
		System.out.println("First value in List = "+l1.getFirst());
		System.out.println("Last value in List = "+l1.getLast());
		System.out.println();
		
		//retrieving element from the given index (binary  search algorithm
		
		System.out.println("Value at index(5) = "+l1.get(5));
		System.out.println("Value at index(13) = "+l1.get(13));
		System.out.println("Value at index(0) = "+l1.get(0));
		System.out.println();
		
		//removing objects
		
		System.out.println(l1.remove(5));
		System.out.println("Elements after remove : "+l1.toString());
		System.out.println("Size = "+l1.size());
		System.out.println();
		
		//inserting objects
		
		l1.add(5, "Golu");
		System.out.println("Elements after remove : "+l1.toString());
		System.out.println("Size = "+l1.size());
		System.out.println();
		l1.add(5, 6);
		System.out.println("Elements after remove : "+l1.toString());
		System.out.println("Size = "+l1.size());
		System.out.println();
		
		//replacing objects
		
		l1.set(5, 19);
		System.out.println("Elements after remove : "+l1.toString());
		System.out.println("Size = "+l1.size());
		System.out.println();
		
		System.out.println("Location of \"true\" = "+l1.indexOf(true));
		System.out.println("Location of \"false\" = "+l1.indexOf(false));
	}
}
