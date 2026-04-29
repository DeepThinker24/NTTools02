package Collection04;

public class Test {
	public static void main(String[] args) {
		NITCollection col = new NITCollection();
		
		System.out.println(col.capacity());
		System.out.println(col.size());
		System.out.println(col);
		System.out.println();
		
		col.add("a");
		col.add("b");
		col.add(5);
		col.add(6.7);
		col.add('p');
		col.add(true);
		col.add(null);
		col.add("a");
		col.add(5);
		col.add(new Ex(5, 6));
	
		System.out.println(col.capacity());
		System.out.println(col.size());
		System.out.println(col);
		System.out.println();
		
		col.add(new Ex(7, 8));
		
		System.out.println(col.capacity());
		System.out.println(col.size());
		System.out.println(col);
		System.out.println();
		
	}
}
