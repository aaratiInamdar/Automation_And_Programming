package Arrays;

public class Array_StringReverse_WithSpaces {

	public static void main(String[] args) {

		String s = "my name is java";
		String temp = s.replace(" ", "");

		int length = temp.length() - 1;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == ' ') {
				System.out.print(s.charAt(i));
			}
			else {
				System.out.print(temp.charAt(length));
				length--;
			}
		}
	}
}
