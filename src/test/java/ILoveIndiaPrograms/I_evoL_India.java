package ILoveIndiaPrograms;

public class I_evoL_India {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="I Love India";
		String[]  arr=s.split(" ");
		
		for(int i=0 ; i<arr.length ; i++)
		{
			String str=arr[i];
//			if(str.equalsIgnoreCase("Love"))
			if(i==1)
			{
				for(int j=str.length()-1 ; j>=0 ;j--)
				{
					System.out.print(str.charAt(j));
				}
			}
			else {
				System.out.print(str);
			}
			System.out.print(" ");			
		}		
	}
}
