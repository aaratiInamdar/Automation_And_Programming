package Arrays;

public class PrintUnique_StringArray {

	public static void main(String[] args) {
		
		String[] s= {"aa" , "ab", "ac", "ab", "ac"};
		int count=1;
		for(int i=0 ; i<s.length ; i++)
		{
			for(int j=0 ; j<i ; j++)
			{
				if(s[i]==s[j])
				{	
					count++;
				} 
			}
			if(count<2)
			{
				System.out.println(s[i]);
			}
		}	
	}
}
