package GrowableArray;

public class Test {
	public static void main(String[] args) {
		NITCollection col = new NITCollection();
		col.add("a");
		col.add("b");
		col.add("c");
		col.add("c");
		col.add("e");
		col.add("e");
		col.add("g");
		
		System.out.println("Elements of Array : ");
		col.printAll();
		System.out.println("=================================");
		System.out.println("Size of Array : "+col.size());
		System.out.println("Capacity of Array : "+col.capacity());
		System.out.println("=================================");
		System.out.println("Value of index[3] : "+col.get(3));
		System.out.println("Value of index[2] : "+col.get(2));
		System.out.println("Value of index[1] : "+col.get(1));
		System.out.println("=================================");
		
		col.replace(3, "d");
		System.out.println("After Replaced");
		col.printAll();
		System.out.println("Size of Array : "+col.size());
		System.out.println("Capacity of Array : "+col.capacity());
		System.out.println("Value of index[3] : "+col.get(3));
		System.out.println("=================================");
		
		col.remove(4);
		System.out.println("After Remove element of index[4] : ");
		col.printAll();
		System.out.println("Size of Array : "+col.size());
		System.out.println("Capacity of Array : "+col.capacity());
		System.out.println("=================================");
		
		col.insert(5, "f");
		System.out.println("After insert element at index[5] : ");
		col.printAll();
		System.out.println("Size of Array : "+col.size());
		System.out.println("Capacity of Array : "+col.capacity());
		System.out.println("=================================");
		
		col.insert(7, "h");
		System.out.println("After insert element at index[7] : ");
		col.printAll();
		System.out.println("Size of Array : "+col.size());
		System.out.println("Capacity of Array : "+col.capacity());
		System.out.println("=================================");
		
		col.insert(8, "i");
		System.out.println("After insert element at index[] : ");
		col.printAll();
		System.out.println("Size of Array : "+col.size());
		System.out.println("Capacity of Array : "+col.capacity());
		System.out.println("=================================");
		
		col.insert(9, "j");
		System.out.println("After insert element at index[] : ");
		col.printAll();
		System.out.println("Size of Array : "+col.size());
		System.out.println("Capacity of Array : "+col.capacity());
		System.out.println("=================================");
		
		col.insert(10, "k");
		System.out.println("After insert element at index[] : ");
		col.printAll();
		System.out.println("Size of Array : "+col.size());
		System.out.println("Capacity of Array : "+col.capacity());
		System.out.println("=================================");
		
	}
}
