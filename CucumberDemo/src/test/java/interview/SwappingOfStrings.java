package interview;

public class SwappingOfStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 = "Hello";
		String s2 = "World";
		
		// Using substring
		
		String s = s1+s2;
		
		System.out.println(s);
		
		// Using substring
		
		String swapped ="";
		
		swapped = s.substring(5, s.length()) + s.substring(0, 5);
		
		System.out.println(swapped);
	}
}