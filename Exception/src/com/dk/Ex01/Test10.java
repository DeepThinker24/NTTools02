package com.dk.Ex01;

public class Test10 {
	public static void main(String[] args) {
		try {
			System.out.println("In OT");
			//System.out.println(10/0);
			try {
				System.out.println(10/0);
			}catch (ArithmeticException e) {
				System.out.println("Do not enter 0 as divisor");
			}catch (NumberFormatException e) {
				System.out.println("In IC");
			}finally {
				System.out.println("In IF");
			}
			System.out.println("After IF");
		}catch (ArithmeticException e) {
			// TODO: handle exception
			System.out.println("In OC");
		}finally {
			System.out.println("In OF");
		}
		System.out.println("After OTCF");
	}
}
