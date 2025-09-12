package TY_Trainer_Java;

public class String_Reverse {

	public static void main(String[] args) {
		String s="i am from Mumbai Maharashtra";
		String[] str=s.split(" ");
		int position=5;
		for(int i=0 ; i<str.length ; i++)
		{		
			if(i==position-1)
			{
				String rev="";
				for(int j=str[i].length()-1 ;j>=0 ; j--)
				{
					 rev =rev+ str[i].charAt(j);				
				}
				System.out.print(rev + " ");
			}
			else {
				System.out.print(str[i] + " ");
			}			
		}
	}
}
