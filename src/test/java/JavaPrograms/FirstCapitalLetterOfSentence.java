package JavaPrograms;

public class FirstCapitalLetterOfSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="i lOve my inDia";
//		String str=s.toLowerCase();
		
//		for(int i=0 ; i<str.length(); i++)
//		{
//			if((i==0) || (str.charAt(i-1)==' '))
//			{
//				char ch=str.charAt(i);
//				char ch2=(char)(ch-32);
//				System.out.print(ch2);
//			}
//			else {
//				System.out.print(str.charAt(i));
//			}
//		}
		
//		alternate approach
		String[] str1=s.split(" ");
		for(int i=0; i<str1.length; i++)
		{
			String s1=str1[i];
		System.out.print(Character.toUpperCase(s1.charAt(0)) + s1.substring(1) + " ");
		}
	}
}
