package Training_HOMEWORK;

public class Num_Pallindrome {

	public static void main(String[] args) {

		int a = 121;
		int orignal = a;
		int rev = 0;

		while (a != 0) {
			int digit = a % 10;
			rev = rev * 10 + digit;
			System.out.print(digit);
			a = a / 10;
		}
		if (rev == orignal) {
			System.out.println(" " + "its pallindrome");
		} else
			System.out.println(" " + "not pallindrome");
	}
}

//String s="vasanth";
//String rev=new StringBuilder(s).reverse().toString();
//System.out.println(rev);