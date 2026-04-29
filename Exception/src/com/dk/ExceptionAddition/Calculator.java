package com.dk.ExceptionAddition;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {
	public static void main(String[] args) throws NegativeNumberException {
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			try {
				System.out.println("\nEnter FNO : ");
				int a = sc.nextInt();
				
				System.out.println("Enter SNO : ");
				int b = sc.nextInt();
				
				int c = Addition.add(a, b);
				System.out.println("Result : "+c);
			}catch (InputMismatchException e) {
				System.out.println("Plz pass only integer");
				sc.nextLine();
			}catch (NegativeNumberException  e) {
				System.out.println(e.getMessage());
			}
		}
	}
}
