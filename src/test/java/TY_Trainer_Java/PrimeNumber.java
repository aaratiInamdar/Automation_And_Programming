package TY_Trainer_Java;

public class PrimeNumber {

//	to check number is prime or not 
	public static void main(String[] args) {
		int a = 9;
		int count = 0;
		for (int i = 1; i <= a; i++) {

			if (a % i == 0) {
				count++;
			}
		}
		if (count == 2) {
			System.out.print(a + "is prime number");
		} else {
			System.out.println(a + " is not a prime number");
		}
	}
}