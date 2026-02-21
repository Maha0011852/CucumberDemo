package interview;

public class ReverseAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "This is a string";
		String reversed="";
		
		for (int i=s.length()-1;i>=0;i--) {
			
			reversed = reversed + s.charAt(i);
		}
			
			System.out.println(reversed);
			
			
		}

	}





