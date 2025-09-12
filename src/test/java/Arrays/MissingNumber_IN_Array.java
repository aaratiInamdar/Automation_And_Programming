package Arrays;

public class MissingNumber_IN_Array {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 6 };
		int temp = 0;

		for (int i = 0; i < arr.length; i++) {

			temp = temp + arr[i];
		}

		int totalOfNumbers = 0;
		for (int j = 1; j <= arr.length + 1; j++) {
			totalOfNumbers = totalOfNumbers + j;
		}
		int missingNumber = totalOfNumbers - temp;
		System.out.println("Missing Number: " + missingNumber);
	}
}
