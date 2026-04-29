package Collection10;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class Test01 {
	public static void main(String[] args) {
		Vector<Object> v1 = new Vector<Object>();
		LinkedList<Object> l1 = new LinkedList<Object>();
		ArrayList<Object> a1 = new ArrayList<Object>();
		
		long time1, time2;
		
		time1 = System.currentTimeMillis();
		System.out.println(time1);
		
		  for(int i=1; i<=1000000; i++) { 
			  v1.add(new Integer(i)); 
		  }
		 
		time2 = System.currentTimeMillis();
		System.out.println(time2);
		System.out.println("v1  adding time: "+ (time2-time1));
		System.out.println();
		
		time1 = System.currentTimeMillis();
		System.out.println(time1);
		for(int i=1; i<=1000000; i++) {
			l1.add(new Integer(i));
		}
		time2 = System.currentTimeMillis();
		System.out.println(time2);
		System.out.println("l1 adding time: "+ (time2-time1));
		System.out.println();
		
		time1 = System.currentTimeMillis();
		System.out.println(time1);
		for(int i=1; i<=1000000; i++) {
			a1.add(new Integer(i));
		}
		time2 = System.currentTimeMillis();
		System.out.println(time2);
		System.out.println("a1 adding time: "+ (time2-time1));
		System.out.println();
		/**/
	}
}
