package ILoveIndiaPrograms;

public class a_idnI_evoLI {

	public static void main(String[] args) {

			String s="I Love India";
			
			for(int i=0 ; i<s.length() ; i++)
			{
				if((s.charAt(i)) == ' ')
				{
					System.out.print(s.charAt(i));
				}	
				
				if(s.charAt(s.length()-1-i) != ' ')
				{
					System.out.print(s.charAt(s.length()-1-i));
				}
			}	
	}
}
