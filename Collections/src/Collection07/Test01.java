package Collection07;

import java.util.LinkedList;

public class Test01 {
	public static void main(String[] args) {
		LinkedList<Object> l1=new LinkedList<Object>();
		System.out.println(l1);
		System.out.println("Size : "+l1.size());
		System.out.println("==================");
		
		l1.add("a");
		l1.add("b");
		l1.add(6);
		l1.add(null);
		l1.add("a");
		l1.add(null);
		System.out.println(l1);
		System.out.println("Size : "+l1.size());
		System.out.println("==================");
		
		l1.add(new Ex(5, 6));
		l1.add(new Ex(50,16));
		l1.add(new Ex(15,60));
		System.out.println(l1);
		System.out.println("Size : "+l1.size());
		System.out.println("==================");
		System.out.println();
		
		System.out.println("=====Retrieving=====");
		
		System.out.println("At [2] : "+l1.get(2));
		System.out.println("At [7] : "+l1.get(3));
		System.out.println("At [8] : "+l1.get(8));
		System.out.println("At [Last] : "+l1.getLast());
		System.out.println("At [size()-1] : "+l1.get(l1.size()-1));
		System.out.println("At [first] : "+l1.getFirst());
		System.out.println("Class name : "+l1.getClass());
		System.out.println("==================");
		System.out.println();
		
		for(int i=1; i<l1.size();i++) {
			System.out.print(l1.get(i)+"    ");
		}
		
		System.out.println("==================");
		System.out.println();
		LinkedList<Object> l2 = new LinkedList<Object>(l1);
		System.out.println("Size l2[] : "+l2.size());
		l2.add(new Ex(5, 6));
		l2.add(new Ex(15, 60));
		System.out.println(l2);
		System.out.println("Size l2[] : "+l2.size());
		System.out.println("Size l1[] : "+l1.size());
		System.out.println();
		System.out.println("=============");
		System.out.println(l1);
		System.out.println(l1.offer(1));
		System.out.println(l1);
		System.out.println("Size l1[] : "+l1.size());
		System.out.println(l2.offerFirst(1));
		System.out.println(l2);
		System.out.println("Size l2[] : "+l2.size());
	}
}
