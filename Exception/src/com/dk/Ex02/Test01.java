package com.dk.Ex02;

import java.util.Scanner;

public class Test01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Example e1 = new Example();
		while(true) {
			try {
				System.out.println("\nEnter number: ");
				int x = sc.nextInt();
				e1.m1(x);
			}catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}
}

class Example{
	void m1(int x) {
		if(x<=0) {
			throw new IllegalArgumentException("Do not pass -ve number or Zero");
		}
		System.out.println("You passed correct value");
	}
}
