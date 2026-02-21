package interview;

import java.util.Arrays;

public class ArrayReverse {
	
	public static void arrayreversee (int a[]) {
		
		int n =a.length;
		System.out.println("Length of the array is" +n);
		int[] reversed = new int[n];
		
		for (int i=0;i<n;i++) {
			
			reversed[i] = a[n-1-i];
			//System.out.println(reversed[i] );
		}
		
		 System.out.println("Reversed array: " + Arrays.toString(reversed));
		
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {1,2,3,4,5};
		arrayreversee(a);
		
		
}
}
