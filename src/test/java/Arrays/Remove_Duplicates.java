package Arrays;

public class Remove_Duplicates {

	public static void main(String[] args) {
		
		int num[] = { 1, 2, 3, 4, 32, 1, 132, 4, 3 };
		for (int i = 0; i < num.length; i++) {
		
			for (int j = i + 1; j < num.length; j++) {
				if (num[i] == num[j]) {
				
					num[j] = Integer.MAX_VALUE;
				}
			}
			if (num[i] != Integer.MAX_VALUE) {
				System.out.println(num[i]);
			}
		}
	}
}
