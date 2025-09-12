package String_Programs;

public class PossibleSubstringIsPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	String s="aarati";
		
		for(int i=0 ; i<s.length(); i++)
		{	
			for(int j=i+1; j<=s.length() ; j++ )
			{
				String s1= s.substring(i,j);
				String s2=new StringBuilder(s1).reverse().toString();
				if(s1.equals(s2))
				{
					System.out.println(s1+ " ");
				}				
			}
		}		
	}
}
