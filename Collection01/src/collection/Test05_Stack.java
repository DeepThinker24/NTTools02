package collection;

import java.util.Stack;

public class Test05_Stack {
	public static void main(String[] args) {
		Stack<Object> s1 = new Stack<Object>();
		System.out.println(s1.size());
		System.out.println(s1.capacity());
		System.out.println(s1);
		System.out.println();
		
		s1.add(1);
		s1.add("A");
		s1.add(null);
		s1.add(null);
		s1.add('a');
		s1.add('b');
		System.out.println(s1.size());
		System.out.println(s1.capacity());
		System.out.println(s1);
		System.out.println();
		
		s1.add(1);
		s1.add("A");
		s1.add(null);
		s1.add(8);
		s1.add("Deepak");
		s1.push(0);
		System.out.println(s1.size());
		System.out.println(s1.capacity());
		System.out.println(s1);
		System.out.println();
		
		System.out.println(s1.pop());
		System.out.println(s1);
		System.out.println(s1.peek());
		System.out.println(s1);
		System.out.println();
		
		System.out.println(s1.get(0));
		//System.out.println(s1.addAll(2,s1));
		System.out.println(s1);
		s1.clear();
		System.out.println(s1);
	}
}
