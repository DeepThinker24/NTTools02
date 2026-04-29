package com.dk.Ex01;

public class Test8 {
	public static void main(String[] args) {
		try {
			System.out.println(10/0);
		}catch(ArithmeticException e) {
			System.out.println("Plz not enter 0 as second number");
		}catch(ArrayIndexOutOfBoundsException e) {
			
		}finally {
			System.out.println("1st Finally block");
		}
		
		try {
			System.out.println("Hello");
		}finally {
			System.out.println("In 2nd finally");
		}
		System.out.println("Before tcf");
		try {
			System.out.println("In try");
			System.out.println(10/0);
			System.out.println(args[0]);
			return;
			//System.exit(0);
		}catch (ArithmeticException e) {
			System.out.println("In catch");
		}finally {
			System.out.println("In 3rd finally");
		}
		System.out.println("After tcf");
	}
}
