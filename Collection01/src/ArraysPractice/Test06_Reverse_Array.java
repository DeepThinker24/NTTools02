package ArraysPractice;

public class Test06_Reverse_Array {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5};
		//int[] arr1 = new int[(arr.length)] ;
		
		/*
		for(int i=0; i<arr.length;i++) {
			arr1[i]=arr[arr.length-1-i];
		}
		for(int i=0; i<arr1.length; i++) {
			System.out.print(arr1[i]+"  ");
		}
		*/
		for(int i=0; i<arr.length/2;i++) {
			int temp=arr[i];
			arr[i]=arr[arr.length-1-i];
			arr[arr.length-1-i]=temp;
		}
		for(int i=0; i<arr.length;i++) {
			System.out.print(arr[i]+"  ");
		}
	}
}
