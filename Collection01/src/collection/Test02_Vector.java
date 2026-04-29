package collection;

import java.util.Vector;

public class Test02_Vector {
	public static void main(String[] args) {
		Vector<Object> vec = new Vector<Object>();
		System.out.println(vec.size());
		System.out.println(vec.capacity());
		System.out.println(vec);
		System.out.println();
		
		vec.add('a');
		vec.add('a');
		vec.add(6);
		vec.add('a');
		vec.add('a');
		vec.add(11);
		
		System.out.println(vec.size());
		System.out.println(vec.capacity());
		System.out.println(vec);
		
		vec.addAll(vec);
		System.out.println(vec.size());
		System.out.println(vec.capacity());
		System.out.println(vec);
		
		vec.add(2, 8);
		System.out.println(vec.size());
		System.out.println(vec.capacity());
		System.out.println(vec);
		
		vec.addAll(2, vec);
		System.out.println(vec.size());
		System.out.println(vec.capacity());
		System.out.println(vec);
		
		vec.addElement(5);
		System.out.println(vec.size());
		System.out.println(vec.capacity());
		System.out.println(vec);
		
		vec.addFirst(5);
		vec.addLast(8);
		System.out.println(vec.size());
		System.out.println(vec.capacity());
		System.out.println(vec);
		
		//vec.clear();
		vec.add(5);
		System.out.println(vec.size());
		System.out.println(vec.capacity());
		System.out.println(vec);
		
		System.out.println();
		System.out.println(vec.size());
		System.out.println(vec.capacity());
		System.out.println(vec);
		
		System.out.println();
		System.out.println(vec.contains(5));
		System.out.println(vec.containsAll(vec));
		System.out.println(vec.getClass());
		System.out.println(vec);
		System.out.println(vec.elementAt(5));
		
		System.out.println(vec.elements());
		System.out.println();
		
		Vector<Object> v2=new Vector<Object>(3);
		System.out.println(v2.size());
		System.out.println(v2.capacity());
		
		v2.add(4);
		v2.add(4);
		v2.add(4);
		v2.add(4);
		System.out.println(v2.size());
		System.out.println(v2.capacity());
		System.out.println();
		
		Vector<Object> v3=new Vector<Object>(3,40);
		System.out.println(v3.size());
		System.out.println(v3.capacity());
		v3.add(44);
		v3.add(44);
		v3.add(44);
		v3.add(44);
		v3.add(44);
		System.out.println();
		System.out.println(v3.size());
		System.out.println(v3.capacity());
		System.out.println(v3.get(3));
		for(int i=0;i<v3.size();i++) {
			System.out.print(v3.get(i)+"    ");
		}
	}
}
