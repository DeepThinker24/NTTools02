package ArraysPractice;

public class Test07_EvenOdd {
	public static void main(String[] args) {
		int[] arr= {5,9,1,3,7,6,4};
		
		int evenCount=0, oddCount=0;
		
		for(int i=0; i<arr.length; i++) {
			if(arr[i]%2==0) {
				evenCount++;
			}
			else {
				oddCount++;
			}
		}
			int[] evenArr= new int[evenCount];
			int[] oddArr=new int[oddCount];
			
			int e=0, o=0;
			
			for(int i1=0; i1<arr.length;i1++) {
				if(arr[i1]%2==0)
					evenArr[e++]=arr[i1];
				else
					oddArr[o++]=arr[i1];
			}
			
			System.out.print("Even Numbers are : ");
			for(int x=0; x<evenArr.length; x++) {
				System.out.print(evenArr[x]+"  ");
			}
			System.out.print("\nOdd Numbers are : ");
			for(int x=0; x<oddArr.length; x++) {
				System.out.print(oddArr[x]+"  ");
			}
	}
}
