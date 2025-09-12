package Arrays;

public class PrintDuplicate_StringArray {
	public static void main(String[] args) {
		String[] arr = { "ab", "ac", "aa", "am", "dad", "mom", "dad", "aa" };
		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			for (int j = i; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
				}
			}
			if (count >= 2) {
				System.out.println(arr[i] + count);
			}
		}
	}
}
