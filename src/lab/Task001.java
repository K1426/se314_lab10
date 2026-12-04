package lab;

public class Task001 {
	
	static String representation[] = {
		"0", "1", "2", "3", "4", "5",
		"6", "7", "8", "9", "A", "B",
		"C", "D", "E", "F", "G", "H",
		"I", "J", "K", "L", "M", "N",
		"O", "P", "Q", "R", "S", "T",
		"U", "V", "U", "W", "Y", "Z"
	};
	
	static String stringValue(int n, int base) {
		String s = "";
		// error for invalid base
		if (base < 2 || base > 36) {
			throw new IllegalArgumentException("Invalid Base: Allowed range is 2 - 36");
		}
		
		//negative integer
		if (n < 0) {
			s += "-";
			n *= -1;
		}
		
		// base case for least significant digit
		if (n < base) {
			return representation[n];
		}
		
		// recursive case for other digits
		return s + stringValue(n / base, base) + representation[n % base];
	}
	
 	public static void main(String[] args) {
 		try {
 			int n = -11, base = 2;
			System.out.printf("%d in base %d: %s\n", n, base, stringValue(n, base));
			
			n = 19;
			base = 8;
			System.out.printf("%d in base %d: %s\n", n, base, stringValue(n, base));
			
			n = 23;
			base = 10;
			System.out.printf("%d in base %d: %s\n", n, base, stringValue(n, base));
			
			n = -45;
			base = 16;
			System.out.printf("%d in base %d: %s\n", n, base, stringValue(n, base));
			
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
 	}
}
