package lab;

public class Task003 {
	static boolean isEven(int n) {
		// negative integers
		if (n < 0)
			n *= -1;
		
		// if 0 return true
		if (n == 0)
			return true;
		
		// otherwise check if previous number is odd
		return isOdd(n - 1);
	}
	
	static boolean isOdd(int n) {
		// negative integers
		if (n < 0)
			n *= -1;
		
		// if 0 return false
		if (n == 0)
			return false;
		
		// otherwise check if previous number is even
		return isEven(n - 1);
	}

	public static void main(String[] args) {
		int n = 33;
		System.out.printf("Is %d even? %b\n", n, isEven(n));
		
		n = 79;
		System.out.printf("Is %d odd? %b\n", n, isOdd(n));
		
		n = -86;
		System.out.printf("Is %d even? %b\n", n, isEven(n));
		
		n = 44;
		System.out.printf("Is %d odd? %b\n", n, isOdd(n));
	}
}