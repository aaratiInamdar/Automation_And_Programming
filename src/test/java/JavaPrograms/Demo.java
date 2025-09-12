package JavaPrograms;

public class Demo {

	public static void main(String[] args) {

		String name ="aarati ankush sanas";
		String[] rev= name.split(" ");
		
		for(int i=rev.length-1; i>=0 ; i--)
		{
			System.out.print(rev[i]+ " ");
		}	
		
		
	}
}
