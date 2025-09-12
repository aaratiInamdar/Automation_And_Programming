package String_Programs;

public class SumOfNumberInGivenString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			String str="aarati3599";
			int sum=0;
			
			for(int i=0 ; i<str.length() ; i++)
			{
				char ch=str.charAt(i);
				
				if(ch>='0' && ch<='9')
				{
//					in order to convert char into CH we have use -48
					sum=sum+ch-48;
				}
			}
			System.out.println(sum);
			
		}

}
