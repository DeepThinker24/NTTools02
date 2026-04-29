package ArraysPractice;

public class Test10_Missing_No_In_Array {
	public static void main(String[] args) {
		int[] a= {1,3,5,4};
		//N=5
		int count = 5;
		int sum_arr=0;
		for(int i=0; i<a.length;i++) {
			sum_arr=sum_arr+a[i];
		}
		int sum_all=(count*(count+1))/2;
		System.out.println("Missing No = "+(sum_all-sum_arr));
	}
}
