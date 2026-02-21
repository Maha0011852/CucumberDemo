package interview;

public class RemoveJunk {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "maha*&laksh$mi";
		
        String clean = s.replaceAll("[^a-zA-Z0-9]", "");
        
        System.out.println(clean);
        
		
		
		}
		

	}


