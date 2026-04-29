package collection;

import java.util.PriorityQueue;

public class Test23_PQ {
	public static void main(String[] args) {
		PriorityQueue<Object> pq = new PriorityQueue<Object>();
		pq.add(23);
		pq.offer(87);
		
		pq.add(23);
		pq.offer(87);
		//pq.add(null);
		//pq.add(null);
		System.out.println(pq.size());
		System.out.println(pq);
		System.out.println(pq.element());
		pq.poll();
		

		System.out.println(pq.size());
		System.out.println(pq);
		
		System.out.println();
		System.out.println(pq.element());
	}
}
