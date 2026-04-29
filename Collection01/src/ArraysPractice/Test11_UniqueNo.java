package ArraysPractice;

public class Test11_UniqueNo {
	public static void main(String[] args) {
		int[] arr= {1,5,9,9,5,1,6};
		int ans =0;
		for (int i = 0; i < arr.length; i++) {
			ans = ans^arr[i];
		}
		System.out.println("Unique No = "+ans+"  ");
	}
}
