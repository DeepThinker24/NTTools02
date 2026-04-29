package ArraysPractice;

public class Test08_FindFrequency {
	 public static void main(String[] args) {

	        int[] arr = {1, 3, 2, 3, 1, 4, 1};

	        for (int i = 0; i < arr.length; i++) {

	            // If already counted, skip
	            if (arr[i] == -1)
	                continue;

	            int count = 1;

	            for (int j = i + 1; j < arr.length; j++) {
	                if (arr[i] == arr[j]) {
	                    count++;
	                    arr[j] = -1; // mark as counted
	                }
	            }

	            System.out.println(arr[i] + " -> " + count);
	        }
	    }
}
