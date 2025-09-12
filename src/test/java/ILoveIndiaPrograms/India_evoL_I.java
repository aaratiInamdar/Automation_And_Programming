package ILoveIndiaPrograms;

public class India_evoL_I {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="I Love India";
		String[]  arr=s.split(" ");
		
		for(int i=arr.length-1 ; i>=0 ; i--)
		{
			String str=arr[i];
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
