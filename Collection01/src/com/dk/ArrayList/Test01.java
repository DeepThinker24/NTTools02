package com.dk.ArrayList;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Test01 {
	public static void main(String[] args) {
		/*
		ArrayList al = new ArrayList(3);
		al.add("a");
		al.add("b");
		al.add(4);
		al.add("Deepak");
			for(int i=0; i<al.size(); i++) {
				System.out.println(al.get(i));
			}
			
			*/
		
		List<Integer> list = Arrays.asList(5,6,9,8,10);
		list.stream().forEach(System.out::print);
		
		System.out.println();
		list.parallelStream().forEach(System.out::print);
		
		System.out.println();
		Arrays.stream(new int[] {5,9,1,6,4,3}).forEach(System.out::print);
		System.out.println();
		
		Stream<Integer> stream1 = list.stream();
		stream1.forEach(System.out::print);
		System.out.println();
		Optional<Integer> s1=Stream.of(1,2,5,6,3).reduce((a,b)->a*b);
			System.out.println(s1.get());
			System.out.println();
			
			int sum = Stream.of(1,2,5,8,3).reduce(1, (a,b)->a*b,Integer::sum);
			System.out.println(sum);
			
			Stream<String> stringStrm =  Stream.of("A","B","C","D","E");
			Optional<String> stringOpt =  stringStrm.reduce((a,b)->a+b);
			System.out.println(stringOpt.get());
			String stringCon =  Stream.of("A","B","C","D","E").reduce("",(a,b)->a+b,String::concat);
			System.out.println(stringCon);
			Stream<Double> doubleStrm = Stream.of(10.5,15.5,20.5,25.5,30.5);
			Double sumOfDoubleValue = doubleStrm.reduce(0.0,(a,b)->a+b,Double::sum);
			System.out.println(sumOfDoubleValue);
		}
}