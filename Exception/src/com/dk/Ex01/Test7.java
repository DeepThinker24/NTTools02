package com.dk.Ex01;

public class Test7 {
	public static void main(String[] args) {
		System.out.println("Before OTC");
		try {
				System.out.println("In OT");
				
				System.out.println("Before ITC");
				//System.out.println(10/0);
				try {
					System.out.println("In IT");
					System.out.println(10/0);
				}catch(ArithmeticException e) {
					System.out.println("Do not pass 0 as divisor(inner catch)");
				}catch(NumberFormatException e) {
					System.out.println("In IC");
				}
				System.out.println("End of OT");
			
		}catch(ArithmeticException e) {
			System.out.println("Do not pass 0 as divisor(outer catch)");
		}catch(NumberFormatException e) {
			System.out.println("In OC");
		}
	}
}
