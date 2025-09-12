package Arrays;

public class Third_Max_INArray {

	public static void main(String[] args) {

		int[] a = { 12, 485, 1, 45, 86, 45,86 };
		int fMAX = Integer.MIN_VALUE;
		int sMAX = Integer.MIN_VALUE;
		int tMAX = Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++) {
			if (fMAX < a[i]) {
				tMAX = sMAX;
				sMAX = fMAX;
				fMAX = a[i];
			} else if (sMAX < a[i]) {
				tMAX = sMAX;
				sMAX = a[i];
			}
			else if(tMAX<a[i] && a[i] !=sMAX ) {
				tMAX = a[i];
			}
		}
		System.out.println("first max number is: " + fMAX);
		System.out.println("second max number is : " + sMAX);
		System.out.println("third max number is : " + tMAX);
	}
}
