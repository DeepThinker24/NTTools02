package com.dk.ArrayList;

import java.util.List;

public class IntermediateOperation {
	public static void main(String[] args) {
			List<Integer> integerList =  List.of(2,3,4,5,6,7,8,9,10,11,12,13,14,15);
			List<Integer> filter = integerList.stream().filter(num->num>10).toList();
			filter.stream().map(num->"Hello").forEach(i->System.out.print(i+" "));
	}
}
