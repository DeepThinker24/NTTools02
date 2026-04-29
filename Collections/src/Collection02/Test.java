package Collection02;

import java.util.ArrayList;

public class Test {
	public static void main(String[] args) {
		int i1 = 5;
		Student s1 = new Student(101, "HK", "CJ", 3500);
		
		System.out.println(i1);
		System.out.println(s1);
		
		int[] ia1= {5,6,7};
		Student[] sa1= {new Student(101, "S1", "CJ", 3500), new Student(102, "S2", "AJ", 2500)};
		
		//Collections
		ArrayList a1 = new ArrayList(3);
		a1.add("a");
		a1.add(5);
		a1.add(new Student(101, "S1", "CJ", 3500));
		a1.add(new Student(102, "S2", "AJ", 2500));
		
		System.out.println(a1.toString());
	}
}
