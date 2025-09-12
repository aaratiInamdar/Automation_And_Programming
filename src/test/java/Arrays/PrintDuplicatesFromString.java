package Arrays;

public class PrintDuplicatesFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] s= {"aarati" , "komal" , "shiv" , "aarati" ,"shiv"};
		
		for(int i=0 ; i<s.length ; i++)
		{
			int count=0;
			for(int j=i ; j<s.length ; j++)
			{
				if(s[i]==s[j])
				{
					count++;
				}
			}
			if(count==2)
			{
				System.out.print(s[i]);
			}
			
			System.out.print(" ");
		}
		
}
}
