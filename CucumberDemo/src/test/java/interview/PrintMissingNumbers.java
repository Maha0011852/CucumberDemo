package interview;

public class PrintMissingNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {3,5,6,7,8,10};
		
	// logic
	for (int i=0;i<=arr.length-2;i++) {
		
		if (arr[i+1]-arr[i]!=1 ) {
		System.out.println(arr[i]+1);
			
		}
		}

	}

}
