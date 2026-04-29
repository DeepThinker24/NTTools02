package collection;

import java.util.ArrayDeque;

public class Test24_ArrayDeque {
	public static void main(String[] args) {
		ArrayDeque<Object> ad = new ArrayDeque<Object>();
		ad.add("a");
		ad.add(5);
		ad.offer(89);
		ad.add('a');
		ad.offer(21);
		System.out.println(ad.size());
		System.out.println(ad);
		System.out.println(ad.peek());
		System.out.println(ad.peek());
		System.out.println(ad.poll());
		System.out.println(ad);
		System.out.println(ad.peek());
		System.out.println(ad.poll());
		System.out.println(ad);
		
		ad.push(1);
		ad.push(12);
		System.out.println(ad);
		System.out.println(ad.peek());
		System.out.println(ad);
		System.out.println(ad.pop());
		System.out.println(ad);
		System.out.println(ad.poll());
		System.out.println(ad);
		
	}
}
