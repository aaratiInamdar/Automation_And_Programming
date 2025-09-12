package JavaPrograms;

public class ReverseWords {

	public static void main(String[] args) {
		
		String name="aarati ankush sanas";
		
		String[] str=name.split(" ");
		
		for( int i=str.length-1; i>=0 ; i--)
		{
			System.out.print(str[i] + " ");
		}
		
	}	
}
