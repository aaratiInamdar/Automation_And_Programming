package String_Programs;

public class PallindromeString {

	public static void main(String[] args) {
		String rev="";
		String s ="mom";
		for(int i=s.length()-1 ; i>=0 ; i--)
		{
			char ch=s.charAt(i);
			rev=rev+ch;		
		}
		if(rev.equalsIgnoreCase(s))
			System.out.println("it is palindrome");
		else {
			System.out.println("it is not palindrome");
		}
	}
}
