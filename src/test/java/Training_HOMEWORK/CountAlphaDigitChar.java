package Training_HOMEWORK;

public class CountAlphaDigitChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="abcd123@!#";
		int alphaCount=0 , digitCount=0 , specialCharCount=0;
		
		for(int i=0 ; i<str.length() ; i++)
		{
			char ch =str.charAt(i);
			
			if(ch>='0' && ch<='9')
	
			{
				digitCount++;
			}
			else if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z'))
			{
				alphaCount++;
			} 
			else {
				specialCharCount++ ;
			}		
		}
		System.out.println("digit :" + digitCount);
		System.out.println("alphaBet :" + alphaCount);
		System.out.println("special :" + specialCharCount);	
	}

}
