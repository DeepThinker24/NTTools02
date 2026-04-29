package Collection10;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class Test03 {
	public static void main(String[] args) {
		Vector<Integer> 	v1 = new Vector<Integer>();
		ArrayList<Integer> 	a1 = new ArrayList<Integer>();
		LinkedList<Integer> l1 = new LinkedList<Integer>();
		
		for(int i=1; i<=1000000; i++) {
			v1.add(new Integer(i));
			a1.add(new Integer(i));
			l1.add(new Integer(i));
		}

		long time1, time2;

		time1 = System.currentTimeMillis();
			//v1.add(0,30000);
			//v1.add(20000,30000);
			v1.add(600000,30000);
		time2 = System.currentTimeMillis();
		System.out.println("V  inserting time: "+ (time2-time1));

		time1 = System.currentTimeMillis();
			//a1.add(0,30000);
			//a1.add(20000,30000);
			a1.add(600000,30000);
		time2 = System.currentTimeMillis();
		System.out.println("a1 inserting time: "+ (time2-time1));
	
		time1 = System.currentTimeMillis();
			//l1.add(0,30000);
			//l1.add(20000,30000);
			l1.add(600000,30000);
		time2 = System.currentTimeMillis();
		System.out.println("l1 inserting time: "+ (time2-time1));
		/**/
	}
}
