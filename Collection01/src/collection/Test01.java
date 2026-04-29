package collection;

public class Test01 {
	public static void main(String[] args) {
		NITCollection col = new NITCollection();
		System.out.println(col.capacity());
		System.out.println(col.size());
		System.out.println(col);
		System.out.println();
		
		col.add("a");
		col.add("b");
		col.add("c");
		col.add(5);
		col.add("Deep");
		col.add('a');
		col.add(null);
		col.add(9);
		col.add("56a");
		col.add('8');
		col.add(9);
		System.out.println(col.capacity());
		System.out.println(col.size());
		System.out.println(col);
		System.out.println();
	}
}
