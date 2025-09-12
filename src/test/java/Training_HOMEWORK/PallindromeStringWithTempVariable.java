package Training_HOMEWORK;

public class PallindromeStringWithTempVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="dad";
		String rev="" ;
		
		for(int i=0 ; i<s.length() ; i++)
		{
			rev=rev+s.charAt(i);
		}
		if(rev.equalsIgnoreCase(s))
		{
			System.out.println("String is pallindrome");
		}
		else {
			System.out.println("String is not pallindrome");
		}
	}
}
