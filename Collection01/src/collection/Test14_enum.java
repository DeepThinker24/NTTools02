package collection;

import java.util.EnumSet;

enum Color{
	RED, BLUE, GREEN, YELLO, PINK;
}

enum TiffinItems{
	PURI, ROTI, KHIR, BRIYANI;
}

enum WeekDays{
	SUNDAY, MONDAY, TUESDAY, THURSDAY, FRIDAYI, SARTURDAY;
}

public class Test14_enum {
	public static void main(String[] args) {
		EnumSet<TiffinItems> e1 = EnumSet.noneOf(TiffinItems.class);
		EnumSet<TiffinItems> e2 = EnumSet.allOf(TiffinItems.class);
		EnumSet<TiffinItems> e3 = EnumSet.of(TiffinItems.BRIYANI, TiffinItems.PURI);
		EnumSet<TiffinItems> e4 = EnumSet.copyOf(e3);
		EnumSet<TiffinItems> e5 = EnumSet.complementOf(e3);
		EnumSet<TiffinItems> e6 = EnumSet.range(TiffinItems.ROTI, TiffinItems.KHIR);
				
		System.out.println(e1.size());
		System.out.println(e1);
		System.out.println();
		
		System.out.println(e2.size());
		System.out.println(e2);
		System.out.println();
		
		
		System.out.println(e3.size());
		System.out.println(e3);
		System.out.println();
		
		
		System.out.println(e4.size());
		System.out.println(e4);
		System.out.println();
		
		
		System.out.println(e5.size());
		System.out.println(e5);
		System.out.println();
		
		
		System.out.println(e6.size());
		System.out.println(e6);
		System.out.println();
		
		e1.add(TiffinItems.BRIYANI);
		System.out.println(e1.size());
		System.out.println(e1);
		System.out.println();
	}
}
