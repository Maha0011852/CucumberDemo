package interview;

public class SwapUsingStringBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 = "Hello";
		String s2 = "World";
		
		StringBuilder sb = new StringBuilder();
		sb.append(s1).append(s2);
		
		System.out.println(sb);
		
		// Swapping of two strings
		
		s1 = sb.substring(s1.length());
		
		System.out.println(s1);
		
		s2 = sb.substring(0, s1.length());
		
		System.out.println(s2);

	}

}
