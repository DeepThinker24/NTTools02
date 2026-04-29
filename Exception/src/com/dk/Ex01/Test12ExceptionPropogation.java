package com.dk.Ex01;

public class Test12ExceptionPropogation {
	public static void main(String[] args) {
		System.out.println("main start");
		m1();
		System.out.println("main end");
	}

	static void m1() {
		System.out.println("m1 start");
		try{	
			m2();
		}catch(Exception e){
			e.printStackTrace();
		}
		System.out.println("m1 end");
	}

	static void m2() {
		System.out.println("m2 start");
		m3();
		System.out.println("m2 end");
	}

	static void m3() {
		System.out.println("m3 start");
		System.out.println(10/0);
		/*try {
			System.out.println(10/0);	
		}catch (ArithmeticException e) {
			// TODO: handle exception
			System.out.println("Don't pass 0");
		}
		
		System.out.println("m3 end");
		*/
	}
}
