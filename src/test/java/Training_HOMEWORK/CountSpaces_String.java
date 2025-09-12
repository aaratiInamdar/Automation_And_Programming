package Training_HOMEWORK;

public class CountSpaces_String {

	public static void main(String[] args) {
		
		String s="hii i am java";
		int count=0;
		for(int i=0 ; i<s.length(); i++)
		{
			if(s.charAt(i)==' ')
			{
				count++;
			}
		}
		System.out.println("spaces in the string are: "+ count);
	}
}