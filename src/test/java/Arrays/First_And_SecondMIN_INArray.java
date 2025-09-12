package Arrays;

public class First_And_SecondMIN_INArray {

	public static void main(String[] args) {

		int[] a = { 2, 3, 7, 3, 45, -2, 8, 0, 2 };

		int fMIN = Integer.MAX_VALUE;
		int sMIN = Integer.MAX_VALUE;
		for (int i = 0; i < a.length; i++) {
			if (fMIN > a[i]) {
				sMIN = fMIN;
				fMIN = a[i];
			} else {
				sMIN = a[i];
			}
		}
		System.out.println("first min number is: " + fMIN);
		System.out.println("second min number is : " + sMIN);
	}
}
