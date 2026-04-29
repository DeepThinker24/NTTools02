package ArraysPractice;

public class Test02_FInd_Smallest_Num {
	public static void main(String[] args) {
		int[] arr = {88,60,23,95,61,45,65};
		int smallest = arr[0];
		/*
		for(int i=0; i< arr.length;i++) {
			if(arr[i]<smallest)
				smallest=arr[i];
		}
		*/
		
		for ( int num : arr) {
			if(num<smallest)
				smallest=num;
		}
		System.out.println("Smallest No. = "+smallest);
	}
}
