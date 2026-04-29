package Collection13_HashMap;

import java.util.LinkedHashSet;

public class ExCollection {
	public static void main(String[] args) {
		LinkedHashSet<Ex>  lhs = new LinkedHashSet<Ex>();
		System.out.println(lhs);
		lhs.add(new Ex(5,6));
		lhs.add(new Ex(50,60));
		
		Ex e1 = new Ex(5,6);
		Ex e2 = new Ex(5,6);
		Ex e3 = new Ex(6,5);
		Ex e4 = new Ex(7,8);
		Ex e5 = e4;
		
		lhs.add(e1);
		lhs.add(e2);
		lhs.add(e3);
		lhs.add(e4);
		lhs.add(e5);
		//lhs.add(new Ex(17,18));
		
		System.out.println("Size : "+lhs.size());
		System.out.println("Elements: "+lhs);
		System.out.println("===============");
		System.out.println();
		
		System.out.println("Ex(6,5), is removed: "+lhs.remove(new Ex(6,5)));
		System.out.println("Size : "+lhs.size());
		System.out.println("Elements: "+lhs);
		System.out.println("===============");
		System.out.println();
		
		System.out.println("Ex(7,8), is removed: "+lhs.remove(e4));
		System.out.println("Size : "+lhs.size());
		System.out.println("Elements: "+lhs);
		System.out.println("===============");
		System.out.println();
		
		System.out.println("Ex(6,5), is removed: "+lhs.remove(e1));
		System.out.println("Size : "+lhs.size());
		System.out.println("Elements: "+lhs);
		System.out.println("===============");
		System.out.println();
		
		System.out.println("Ex(17,18), is removed: "+lhs.remove(new Ex(17,18)));
		System.out.println("Size : "+lhs.size());
		System.out.println("Elements: "+lhs);
		System.out.println("===============");
		System.out.println();
		
	}
}
