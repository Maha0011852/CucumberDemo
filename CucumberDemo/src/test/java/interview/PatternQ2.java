package interview;

public class PatternQ2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * 1 2 3 4 5 6
		 * 1 2 3 4 5 
		 * 1 2 3 4 
		 * 1 2 3 
		 * 1 2 
		 * 1
		 */
		
		int n= 6;
		
		 for (int i = n; i >= 1; i--) {      // controls rows
	            for (int j = 1; j <= i; j++) {     // prints numbers
	                System.out.print(j + " ");
	            }
	            System.out.println();              // move to next line
	        }

	}

}
