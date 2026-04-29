package com.dk.Ex01;

public class Test5 {
	public static void main(String[] args) {
		try{
			int a = Integer.parseInt(args[0]);
			//int b = Integer.parseInt("b");
			//System.out.println(10/0);

		}catch(Exception e) {
			e.printStackTrace();

			System.out.println("==========================");
			System.out.println(e); //e.toString()

			System.out.println("==========================");
			System.out.println(e.getMessage()); 
		}
	}
}
