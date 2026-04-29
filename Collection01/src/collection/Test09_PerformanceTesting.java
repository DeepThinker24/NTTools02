package collection;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class Test09_PerformanceTesting {
	public static void main(String[] args) {
		Vector<Integer> v1=new Vector<Integer>();
		ArrayList<Integer>a1 = new ArrayList<Integer>();
		LinkedList<Integer> l1 = new LinkedList<Integer>();
		
		long time1;
		long time2;
		
		for(int i=0; i<=100000;i++) {
			v1.add(i);
			a1.add(i);
			l1.add(i);
		}
		time1=System.currentTimeMillis();
		for(int i=0; i<=100000;i++) {
			v1.get(i);
		}
		time2=System.currentTimeMillis();
		System.out.println("V retrieving time : "+(time2-time1));
		
		time1=System.currentTimeMillis();
		for(int i=0; i<=100000;i++) {
			a1.get(i);
		}
		time2=System.currentTimeMillis();
		System.out.println("A retrieving time : "+(time2-time1));
		
		time1=System.currentTimeMillis();
		for(int i=0; i<=100000;i++) {
			l1.get(i);
		}
		time2=System.currentTimeMillis();
		System.out.println("L retrieving time : "+(time2-time1));
		
	}
}
