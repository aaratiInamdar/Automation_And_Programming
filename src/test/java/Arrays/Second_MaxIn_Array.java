package Arrays;

public class Second_MaxIn_Array {
	public static void main(String[] args) {

		int[] arr = { 2, 3, 4, 5, 1, 34, 7, 5, 567 };
		int fMAX = Integer.MIN_VALUE;
		int sMAX = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (fMAX < arr[i]) {
				sMAX = fMAX;
				fMAX = arr[i];
			} else if (sMAX < arr[i] && arr[i] != fMAX) {
				sMAX = arr[i];
			}
		}
		System.out.println("first max number is: " + fMAX);
		System.out.println("second max number is : " + sMAX);
	}
}
