package ArraysPractice;

public class Test15_Factors {
	public static void main(String[] args) {
		int num = 20;
		System.out.print("Factors are : ");
		for(int i=1; i<=num/2; i++) {
			if(num%i==0) {
				System.out.print(i+"  ");
			}
		}
		System.out.println(20);
	}
}
