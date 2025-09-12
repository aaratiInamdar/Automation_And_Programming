package JavaPrograms;

public class AlternativeChars {

	public static void main(String[] args) {	
		String str="tekpyramid";
		
		StringBuilder builder=new StringBuilder();
		
		for(int i=0 ; i<str.length() ; i+=2)
		{
			builder.append(str.charAt(i));
		}
			System.out.println(builder);
	}
}