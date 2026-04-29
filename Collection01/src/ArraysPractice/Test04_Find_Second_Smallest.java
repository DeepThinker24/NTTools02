package ArraysPractice;

public class Test04_Find_Second_Smallest {
	public static void main(String[] args) {
		int[] arr= {56,98,23,41,25,67};
		int smallest = arr[0];
		int sec_smallest = arr[0];
		for(int i=0; i<arr.length; i++) {
			if(arr[i]<smallest) {
				sec_smallest=smallest;
				smallest=arr[i];
			}
			else if(arr[i]<sec_smallest && arr[i] > smallest){
				sec_smallest=arr[i];
			}
		}
		System.out.println("Smallest :: "+smallest);
		System.out.println("Sec_Smallest :: "+sec_smallest);
	}
}
