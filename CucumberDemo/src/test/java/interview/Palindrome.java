package interview;

public class Palindrome {
	
	public static void palindromeCheck (String s) {
		
		char arr[] = s.toCharArray();
		String rev = "";
		for (int i=arr.length-1;i>=0;i--) {
			
			rev = rev + arr[i];
			
			
		}
		System.out.println(rev);
		if (s.equals(rev)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("Not a plaindrome");
		}
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "madam";
		palindromeCheck(s);

	}

}
