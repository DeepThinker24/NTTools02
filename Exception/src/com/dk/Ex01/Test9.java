package com.dk.Ex01;

public class Test9 {
	public static void main(String[] args) {
		System.out.println("main start");
		System.out.println("Result: "+m1());
		
		m2();
		System.out.println("main end");
	}
	@SuppressWarnings("finally")
	static int m1() {
		try {
			System.out.println("In try");
			return 10;
		}catch(ArithmeticException e) {
			System.out.println("In catch");
			return 20;
		}finally {
			System.out.println("In finally");
			return 50;
		}
	}
	@SuppressWarnings("finally")
	static  void m2() {
		try {
			System.out.println(10/2);
		}finally {
			System.out.println(30/5);
		}
	}
}
