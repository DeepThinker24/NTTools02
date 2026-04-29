package ArraysPractice;

public class Test13_PerfectNumber {
	public static void main(String[] args) {
		int num = 6;
		int num1=0;

		for(int i=1;i<=num/2;i++) {
			num1=num1+i;
		}
		if(num==num1)
			System.out.println("Perfect No.");
		else
			System.out.println("Not Perfect No.");
	}
}
