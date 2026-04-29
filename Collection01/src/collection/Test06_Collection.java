package collection;

public class Test06_Collection {
	public static void main(String[] args) {
		NITCollection col = new NITCollection();
		System.out.println(col.size());
		System.out.println(col.capacity());
		System.out.println(col);
		System.out.println();
		col.add(1);
		col.add(6);
		col.add("DK");
		col.add('a');
		col.add('c');
		col.add(null);
		col.add(null);
		col.add(6.7);
		col.add(10);
		System.out.println(col.size());
		System.out.println(col.capacity());
		System.out.println(col);
		System.out.println();
		
		col.add(new Sa(6,5));
		col.add(new Ex(5,6));
		System.out.println(col.size());
		System.out.println(col.capacity());
		System.out.println(col);
		System.out.println();
		
		System.out.println(col.contains('a'));
		System.out.println(col.contains(new String("DK")));
		System.out.println(col.contains(new Sa(6,5)));
		System.out.println(col.contains(new Ex(6,5)));
	}
}
