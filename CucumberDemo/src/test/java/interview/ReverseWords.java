package interview;

import java.util.Arrays;

public class ReverseWords {
	
	public static void reversewords (String s) {
		
		//Split the string
		String arr[] = s.split(" ");
		String reversed[] = new String[arr.length];
		
		//printing in reverse
		
		for (int i=0;i<arr.length;i++) {
			
			reversed[i] =arr[arr.length-1-i];
			System.out.println(reversed[i]);
			
		}
		
		
		
	
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Hello World";
		reversewords(s);

	}

}
