package Collection03;

import java.util.ArrayList;

public class Test {
	public static void main(String[] args) {
		Factory bajaj = new Factory();
		ArrayList bikeList = bajaj.order(9);
		System.out.println(bikeList);
	}
}
