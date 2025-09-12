package Arrays;

public class MergeTwoArrays {

	public static void main(String[] args) {

		int[] num1 = { 1, 2, 3 };
		int[] num2 = { 2, 4, 5 };
		int[] mergedArray = new int[num1.length + num2.length];

		for (int i = 0; i < num1.length; i++) {
			mergedArray[i] = num1[i];
		}

		for (int i = 0; i < num2.length; i++) {
			mergedArray[num1.length + i] = num2[i];
		}

		System.out.print("Merged Array: ");
		for (int i = 0; i < mergedArray.length; i++) {
			System.out.print(mergedArray[i] + " ");
		}
	}
}