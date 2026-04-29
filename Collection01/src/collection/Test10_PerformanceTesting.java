package collection;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class Test10_PerformanceTesting {
	public static void main(String[] args) {
		Vector<Integer> v1=new Vector<Integer>();
		ArrayList<Integer> a1 =new ArrayList<Integer>();
		LinkedList<Integer> l1 = new LinkedList<Integer>();
		
		for(int i=0;i<=1000000;i++) {
			v1.add(i);
			a1.add(i);
			l1.add(i);
		}
		
		long time1, time2;
		
		/*
		time1=System.currentTimeMillis();
		for(int i=0;i<=10000;i++) {
			v1.contains(i);
		}
		time2=System.currentTimeMillis();
		System.out.println("Time taken by V1 "+(time2-time1));
		
		time1=System.currentTimeMillis();
		for(int i=0;i<=10000;i++) {
			a1.contains(i);
		}
		time2=System.currentTimeMillis();
		System.out.println("Time taken by A1 "+(time2-time1));
		
		time1=System.currentTimeMillis();
		for(int i=0;i<=10000;i++) {
			l1.contains(i);
		}
		time2=System.currentTimeMillis();
		System.out.println("Time taken by L1 "+(time2-time1));
		*
		
		time1 = System.currentTimeMillis();
		for(int i=0; i<=1000;i++) {
			v1.add(600000,30000);
		}
		time2 = System.currentTimeMillis();
		System.out.println("V1  inserting time: "+ (time2-time1));

		time1 = System.currentTimeMillis();
		for(int i=0; i<=1000;i++) {
			a1.add(600000,30000);
		}
		time2 = System.currentTimeMillis();
		System.out.println("A1 inserting time: "+ (time2-time1));

		time1 = System.currentTimeMillis();
		for(int i=0; i<=1000;i++) {
			l1.add(600000,30000);
		}
		time2 = System.currentTimeMillis();
		System.out.println("L1 inserting time: "+ (time2-time1));
		*/
		
		time1 = System.currentTimeMillis();
		for(int i=0; i<=1000;i++) {
			v1.remove(30000);
		}
		time2 = System.currentTimeMillis();
		System.out.println("V1  removing time: "+ (time2-time1));

		time1 = System.currentTimeMillis();
		for(int i=0; i<=1000;i++) {
			a1.remove(30000);
		}
		time2 = System.currentTimeMillis();
		System.out.println("A1 removing time: "+ (time2-time1));

		time1 = System.currentTimeMillis();
		for(int i=0; i<=1000;i++) {
			l1.remove(30000);
		}
		time2 = System.currentTimeMillis();
		System.out.println("L1 removing time: "+ (time2-time1));

	}
}
