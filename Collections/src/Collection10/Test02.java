package Collection10;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class Test02 {
	public static void main(String[] args) {
		Vector<Integer> v1 = new Vector<Integer>();
		ArrayList<Integer> a1 = new ArrayList<Integer>();
		LinkedList<Integer> l1 = new LinkedList<Integer>();
		
		long time1, time2;
		
		time1= System.currentTimeMillis();
		System.out.println(time1);
		for(int i=0; i<=100000;i++) {
			v1.add(new Integer(i));
			a1.add(new Integer(i));
			l1.add(new Integer(i));
		}
		time1=System.currentTimeMillis();
		for(int i=0; i<=100000; i++) {
			v1.get(i);
		}
		time2= System.currentTimeMillis();
		System.out.println(time2);
		System.out.println("v1 retrieving time : "+(time2-time1));
		
		System.out.println(v1.contains(30000));
		System.out.println(a1.contains(30000));
		System.out.println(l1.contains(30000));
	}
}

