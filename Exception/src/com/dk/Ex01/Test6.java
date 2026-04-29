package com.dk.Ex01;

public class Test6 {
	public static void main(String[] args) {
		try {

			int a = Integer.parseInt(args[0]);
			//System.out.println(10/a);
			
		}catch(Exception e) {
			//print complete informtation about this exception			
			e.printStackTrace();
			System.out.println("===============");
			
			//print only exception class and error message
			System.out.println(e.toString());
			System.out.println("===============");
			
			//print only error message			
			System.out.println(e.getMessage());
			
		}
	}
}
