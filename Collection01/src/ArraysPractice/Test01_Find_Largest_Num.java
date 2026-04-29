package ArraysPractice;

public class Test01_Find_Largest_Num {
	public static void main(String[] args) {
		int[] arr = {55,9,6,30,80,65,20};
		int large = arr[0];
		/*
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>large) {
				large = arr[i];
			}
		}
		System.out.println(large);
		*/
		
		for (int i : arr) {
			if(i>large)
				large=i;
		}
		System.out.println(large);
		
		//My name is Deep
	}
}
