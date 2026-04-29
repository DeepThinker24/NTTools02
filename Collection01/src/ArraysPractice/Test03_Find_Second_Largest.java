package ArraysPractice;

public class Test03_Find_Second_Largest {
	public static void main(String[] args) {
		
		int[] arr= {56,98,12,32,45,85,25};
		int largest=arr[0];
		int sec_largest=arr[0];
		for(int i = 0; i<arr.length; i++) {
			if(arr[i]>largest) {
				sec_largest=largest;
				largest=arr[i];
			}
			else if(arr[i]>sec_largest && arr[i]<largest) {
				sec_largest=arr[i];
			}
		}
		System.out.println("Largest :: "+largest);
		System.out.println("Sec_Largest :: "+sec_largest);
		
		/*
		TreeSet<Integer> t1 = new TreeSet<Integer>();
		t1.add(56);
		t1.add(98);
		t1.add(12);
		t1.add(32);
		t1.add(45);
		t1.add(85);
		t1.add(25);
		System.out.println(t1);
		int largest = t1.last();
		int sec_largest= t1.lower(largest);
		System.out.println(largest);
		System.out.println(sec_largest);
		*/
	}
}
