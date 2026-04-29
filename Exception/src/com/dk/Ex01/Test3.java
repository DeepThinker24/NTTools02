package com.dk.Ex01;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Test3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean b = true;
		loop:while(b) {
			try {
				System.out.print("Enter 1st number : ");
				int first = sc.nextInt();
				System.out.print("Enter 2nd number : ");
				int second = sc.nextInt();
				int Result = first/second;
				
				System.out.println("Result : "+Result);
				
			}catch(ArrayIndexOutOfBoundsException e) {
				System.out.println("Plz pass atleast two integer");
				System.out.println("As 10 20");
			}catch(NumberFormatException e) {
				System.out.println("Plz enter only integer");
			}catch(ArithmeticException e) {
				System.out.println("Do not pass 0 as second number");
			}catch(InputMismatchException e) {
				System.out.println("Plz pass integer only");
				sc.nextLine();
			}
		}
	}
}
