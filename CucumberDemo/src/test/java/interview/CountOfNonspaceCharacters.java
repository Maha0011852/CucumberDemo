package interview;

public class CountOfNonspaceCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		String s = "This is a string";
		
		char[] arr = s.toCharArray();
		
		int count = 0;
		
		for (int i=0;i<arr.length;i++) {
			
			if (arr[i] != ' ' ) {
				
				count++;
				
				
			}
			
			
		}
		System.out.println(count);

	}

}
