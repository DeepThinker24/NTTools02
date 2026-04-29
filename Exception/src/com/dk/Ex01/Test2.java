package com.dk.Ex01;

public class Test2 {
	public static void main(String[] args) {
		System.out.println("main start");
		
		try {		
			System.out.println(10/0);
		} catch(ArithmeticException e){
			System.out.println("Do not pass second value as zero");
		}

		System.out.println("main end");
	}
}
