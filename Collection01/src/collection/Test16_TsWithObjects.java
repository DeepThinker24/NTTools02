package collection;

import java.util.Comparator;
import java.util.Hashtable;
import java.util.TreeSet;

public class Test16_TsWithObjects {
	public static void main(String[] args) {
		TreeSet<A> t1 = new TreeSet<A>();
		System.out.println(t1.add(new A(1)));
		System.out.println(t1.add(new A(1)));
		System.out.println(t1.add(new A(6)));
		System.out.println(t1.add(new A(6)));
		System.out.println(t1.add(new A(8)));
		System.out.println(t1.add(new A(7)));
		System.out.println(t1);
		System.out.println();
		
		TreeSet<Ex> t2 = new TreeSet<Ex>();
		System.out.println(t2.add(new Ex(5, 6)));
		System.out.println(t2.add(new Ex(5, 6)));
		System.out.println(t2.add(new Ex(7, 8)));
		System.out.println(t2.add(new Ex(4, 9)));
		System.out.println(t2.add(new Ex(4, 9)));
		System.out.println(t2.add(new Ex(4, 8)));
		System.out.println(t2);
		System.out.println();
		
		TreeSet<Sa> t3 = new TreeSet<Sa>();
		System.out.println(t3.add(new Sa(7, 8)));
		System.out.println(t3.add(new Sa(8, 9)));
		System.out.println(t3.add(new Sa(8, 9)));
		System.out.println(t3.add(new Sa(8, 6)));
		System.out.println(t3);
		
		TreeSet<String> t4 = new TreeSet<String>();
		System.out.println(t4.add("A"));
		System.out.println(t4.add("B"));
		System.out.println(t4.add("C"));
		System.out.println(t4);
		System.out.println();
		
		TreeSet<Integer> t5 = new TreeSet<>( 
				new Comparator<Integer>() {
					public int compare(Integer i1, Integer i2) {
						return i1.compareTo(i2);//sort the elements in ascending order
						//return i2.compareTo(i1);//sort the elements in descending order
					}
				}
			);
		t5.add(6);
		t5.add(8);
		System.out.println(t5.add(8));
		System.out.println(t5);
		
		TreeSet<Float> t6 = new TreeSet<>(
					new Comparator<Float>() {
						public int compare(Float f1, Float f2) {
							return f1.compareTo(f2);
						}
					}
				);
		
		TreeSet<Double> t7 = new TreeSet<>(
					new Comparator<Double>() {
						public int compare(Double d1, Double d2) {
							return d1.compareTo(d2);
						}
					}
				);
		
		TreeSet<Long> t8 = new TreeSet<>(
					new Comparator<Long>() {
						public int compare(Long l1, Long l2) {
							return l1.compareTo(l2);
						}
					}
				);
		System.out.println(t8.add(3l));
		System.out.println(t8.add(3l));
		System.out.println(t8.add(55l));
		System.out.println(t8.add(986l));
		System.out.println(t8);
		System.out.println(t8.size());
		
		TreeSet<Integer> t9 = new TreeSet<>(
					new Comparator<Integer>() {
						public int compare(Integer i1, Integer i2) {
							return i1.compareTo(i2);
						}
					}
				);
		TreeSet<Float> t10 = new TreeSet<>(
				new Comparator<Float>() {
					public int compare(Float f1, Float f2) {
						return f1.compareTo(f2);
					}
				}
			);
		
		TreeSet<Double> t11 = new TreeSet<>(
					new Comparator<Double>() {
						public int compare(Double d1, Double d2) {
							return d1.compareTo(d2);
						}
					}
				);
		TreeSet<Integer> i12 = new TreeSet<Integer>(
					new Comparator<Integer>() {
						public int compare(Integer i1, Integer i2) {
							return i1.compareTo(i2);
						}
					}
				);
		System.out.println(i12.add(78));
		System.out.println(i12.add(78));
		System.out.println(i12);
		System.out.println();
		
		TreeSet<Sonu> t14 = new TreeSet<Sonu>(
					new Comparator<Sonu>() {
						public int compare(Sonu s1, Sonu s2) {
							if(s1.age != s2.age) {
								return s1.age-s2.age;
							}
							else
								return s1.name.compareTo(s2.name);
						}
					}
				);
		System.out.println(t14.add(new Sonu(45, "Gandu")));
		System.out.println(t14.add(new Sonu(25, "Gandu")));
		System.out.println(t14.add(new Sonu(45, "Loru")));
		System.out.println(t14);
		System.out.println("=====================================");
		
		System.out.println("=======Ankit_Class========");
		TreeSet< Ankit> t15 = new TreeSet<Ankit>();
		System.out.println(t15.add(new Ankit(15, "Bhola")));
		System.out.println(t15.add(new Ankit(15, "Jha")));
		System.out.println(t15);
		System.out.println(t15.contains(new Ankit(15, "Jh")));
		
		TreeSet<Ankit> t16 = new TreeSet<Ankit>(
					new Comparator<Ankit>() {
						public int compare(Ankit a1, Ankit a2) {
							if(a1.age != a2.age)
								return a1.age-a2.age;
							else
								return a1.name.compareTo(a2.name);
						}
					}
				);
		
		
		/*
		TreeSet<Deepak> t13 = new TreeSet<Deepak>();
		System.out.println(t13.add(new Deepak(56)));
		System.out.println(t13.add(new Deepak(25)));
		System.out.println(t13);
		*/
		System.out.println();
		
		TreeSet<Student> t17= new TreeSet<Student>();
		System.out.println(t17.add(new Student(5, "Mayank")));
		System.out.println(t17.add(new Student(5, "Mayank")));
		
		TreeSet<Student> t18 = new TreeSet<Student>(
					new Comparator<Student>() {
						public int compare(Student s1, Student s2) {
							if(s1.age != s2.age)
								return s1.age-s2.age;
							else
								return s1.name.compareTo(s2.name);
						}
					}
				);
	}
}

class A implements Comparable<A>{
	private int x;
	A(int x){
		this.x=x;
	}
	@Override
	public String toString() {
		//return "A("+x+")";
		return " "+x;
	}
	
	@Override
	public int compareTo(A o) {
		//return this.x- o.x;
		return o.x-this.x;
		//return 0;
	}
}

class Deepak implements Comparable<Deepak>{
	private int age;
	Deepak(int age){
		this.age=age;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Deepak("+age+")";
	}
	@Override
	public int compareTo(Deepak o) {
		// TODO Auto-generated method stub
		return this.age-o.age;
	}
}

class Ankit implements Comparable<Ankit>{
	int age;
	String name;
	Ankit(int age, String name){
		this.age=age;
		this.name=name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Ankit("+age+ ", "+name+")";
	}
	@Override
	public int compareTo(Ankit o) {
		if(this.age != o.age)
			return this.age-o.age;
		else
			return this.name.compareTo(o.name);
	}
}

class Student implements Comparable<Student>{
	 int age;
	String name;
	
	Student(int age, String name){
		this.age=age;
		this.name=name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Student("+age+", "+name+")";
	}
	@Override
	public int compareTo(Student o) {
		// TODO Auto-generated method stub
		if(this.age != o.age)
			return this.age-o.age;
		else
			return this.name.compareTo(o.name);
	}
}