package Arrays;

public class RemoveDuplicates_StringArray {

	public static void main(String[] args) {
		
		String[] s= {"ab","ab","aa","bc","ab"};
		
		for(int i =0 ; i<s.length ; i++)
		{
			boolean local=false;
			
			for(int j=0 ; j<i ; j++)
			{
				if(s[i].equals(s[j]))
				{
					local=true;
					break;
				}
			}
			if (local==false) {
				System.out.println(s[i]);
			}
		}
	}
}
