package TY_Trainer_Java;

public class PrimeNumberInRange {
	public static void main(String[] args) {
//		int a=20 ;
//		print prime numbers between 1 to 20
		for (int a = 1; a <= 100; a++) {
			int count = 0;
			for (int i = 1; i <= a; i++) {
				if (a % i == 0) {
					count++;
				}
			}
			if (count == 2) {
				System.out.println(a);
			}
		}
	}
}
