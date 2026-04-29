package Collection06;

import java.util.Vector;

import Collection07.Ex;

public class Test {
	public static void main(String[] args) {
		Vector<Object> v1 = new Vector<Object>();
		System.out.println(v1.capacity());
		System.out.println(v1.size());
		System.out.println(v1);
		System.out.println("================");
		
		Vector<Object> v2 = new Vector<Object>();
		System.out.println(v2.capacity());;
		System.out.println(v2.size());
		System.out.println(v2);
		System.out.println("================");
		
		v2.add("a");
		v2.add("b");
		v2.add("c");
		v2.add("d");
		v2.add("e");
		System.out.println(v2.capacity());;
		System.out.println(v2.size());
		System.out.println(v2);
		System.out.println("================");
		
		Vector<Object> v3=new Vector<Object>(3, 4);
		System.out.println(v3.capacity());;
		System.out.println(v3.size());
		System.out.println(v3);
		v3.add("a");
		v3.add("b");
		v3.add("c");
		//v3.add("d");
		System.out.println();
		System.out.println(v3.capacity());;
		System.out.println(v3.size());
		System.out.println(v3);
		System.out.println("================");
		
		Vector<Object> v4 = new Vector<Object>(3);
		System.out.println(v4.capacity());
		System.out.println(v4.size());
		System.out.println(v4);
		
		v4.add("a");
		v4.add("b");
		v4.add("b");
		v4.add("a");
		v4.add("b");
		v4.add("b");
		v4.add("b");
	
		System.out.println();
		System.out.println(v4.capacity());
		System.out.println(v4.size());
		System.out.println(v4);
		System.out.println("================");
		
		Vector<Object> v5 =new Vector<Object>(v4);
		v5.add(5);
		System.out.println(v5.capacity());
		System.out.println(v5.size());
		System.out.println(v5);
		System.out.println("================");
		
		Vector<Object> v6 = new Vector<Object>();
		v6.add(new Ex(5,6));
		System.out.println(v6.capacity());
		System.out.println(v6.size());
		System.out.println(v6);
		System.out.println();
		
		System.out.println("========Retrieving========");
		System.out.println();
		
		System.out.println("v2[1] : "+v2.get(1));
		Object obj = v2.get(2);
		System.out.println("v2[2] : "+obj);
		System.out.println(v2.get(v2.size()-1));
		System.out.println("=========================");
		
		for(int i=0; i<v4.size();i++) {
			System.out.print(v4.get(i)+"	");
		}
		
	}
}
