package Training_HOMEWORK;

public class Java_addNumbers_InProgram {

	public static void main(String[] args) {
		
		String s="java is invented in 1992 and used in 2025";
		int sum=0;
		for(int i=0 ; i<s.length() ; i++)
		{
			char ch=s.charAt(i);		
			if(ch>=48 && ch<=57)
			{			
				sum=sum +Integer.parseInt(""+ch);
			}			
		}		
		System.out.println(sum);
	}
}