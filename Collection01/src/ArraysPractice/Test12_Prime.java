package ArraysPractice;

public class Test12_Prime {
	public static void main(String[] args) {
		int num=26;
		boolean isPrime=true;
		
		if(num<=1) {
			isPrime=false;
		}
		for (int i = 2; i <=(num/2); i++) {
				if(num%i==0) {
					isPrime=false;
					break;
				}
				else
					isPrime=true;
			}
		if(isPrime==true)
			System.out.println("Prime No");
		else
			System.out.println("Not Prime number");
	}
}
