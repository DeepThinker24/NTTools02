package Collection13_HashMap;

import java.util.LinkedHashSet;

public class Company {
	public static void main(String[] args) {
		LinkedHashSet<Employee> empSet = new LinkedHashSet<Employee>();
		
		empSet.add(new Employee(101, "HB", 10000, "Java"));
		empSet.add(new Employee(101, "HB", 10000, "Java"));
		empSet.add(new Employee(102, "HB", 10000, "Java"));
		empSet.add(new Employee(101, "HB", 10000, "Java"));
		empSet.add(new Employee(102, "MB", 100000, "Java"));
		
		System.out.println(empSet);
	}
}
