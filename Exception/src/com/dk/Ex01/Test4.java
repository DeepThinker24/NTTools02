package com.dk.Ex01;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Test4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		boolean boo = true;
		while(boo) {
				int a=0;
				int b=0;
				while(true) {
					try {
						System.out.print("Enter First Number : ");
						a = sc.nextInt();
						break;
					}catch(InputMismatchException e) {
						System.out.println("Plz enter only Integer");
						sc.nextLine();
					}
				}
				
				while(true) {
					try {
						System.out.print("Enter Second Number : ");
						b = sc.nextInt();
						
						if(b==0) {
							System.out.println("Do not pass second value as 0");
						}
						else {
							break;
						}
					}catch(InputMismatchException e) {
						System.out.println("Plz enter only Integer");
						sc.nextLine();
					}
				}
				
				int result = a/b;
				System.out.println("Result : "+result);
				sc.nextLine();
				
				System.out.print("If you wants to close the Application type 'Y' if not, type 'N' : ");
				String s = sc.nextLine();
				if(s.equalsIgnoreCase("Y")) {
					boo=false;
				}
		}
	}
}
