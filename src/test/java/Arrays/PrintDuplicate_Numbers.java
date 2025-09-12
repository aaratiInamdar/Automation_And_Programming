package Arrays;

public class PrintDuplicate_Numbers {

	public static void main(String[] args) {
		int num[] = { 1, 2, 3, 4, 32, 1, 132, 4, 3 };
		for (int i = 0; i < num.length; i++) {
			int count = 1;
			for (int j = i + 1; j < num.length; j++) {
				if (num[i] == num[j]) {
					count++;
					num[j] = Integer.MAX_VALUE;
				}
			}
			if (num[i] != Integer.MAX_VALUE && count > 1) {
				System.out.println(num[i] + "---->" + count);
			}
		}
	}
}