package Collection07;

import java.util.Stack;

public class Test02 {
	Stack<Object>  obj1= new Stack<Object>();
	public void m1() {
		Stack<Object>  obj1= new Stack<Object>();
		obj1.add("a");
		this.obj1.add(9);
		System.out.println(obj1);
		System.out.println(this.obj1);
	}
	public static void main(String[] args) {
		Stack<Object> s1 = new Stack<Object>();
		System.out.println("Size : "+s1.size());
		System.out.println("Capacity : "+s1.capacity());
		System.out.println("Stack elements "+s1);
		System.out.println("===================");
		
		s1.add(null);
		s1.add(5);
		s1.add("a");
		s1.add(null);
		s1.add(5);
		s1.add("a");
		s1.add(null);
		s1.add(5);
		s1.add("a");
		System.out.println("Size : "+s1.size());
		System.out.println("Stack elements "+s1);
		System.out.println("===================");
		s1.add(1, "b");
		s1.add ("Deepak");
		System.out.println("Size : "+s1.size());
		System.out.println("Capacity : "+s1.capacity());
		System.out.println("Stack elements "+s1);
		System.out.println("===================");
		System.out.println(s1.peek());
		System.out.println("===================");
		s1.pop();
		System.out.println("Size : "+s1.size());
		System.out.println("Capacity : "+s1.capacity());
		System.out.println("Stack elements "+s1);
		System.out.println("===================");
		System.out.println(s1.search("b"));
		System.out.println(s1.empty());
		System.out.println(s1);
		System.out.println(s1.remove(5));
		System.out.println(s1);
		
		System.out.println();
		
		Stack<Object> s2 = new Stack<Object>();
		System.out.println(s2.isEmpty());
		
		System.out.println("=====================");
		Test02 m1 = new Test02();
		m1.m1();
		
		System.out.println(s1.contains("a"));
		System.out.println(s1.lastIndexOf("a"));
		System.out.println(s1.indexOf(8));
		
		s1.set(5, "Sonu");
		System.out.println(s1);
		//s1.insertElementAt(m1, 0);
		System.out.println(s1.lastIndexOf(true));
	}
}
