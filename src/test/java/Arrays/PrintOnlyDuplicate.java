package Arrays;

public class PrintOnlyDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a= {1,2,3,4,4,3,2,1,5,6};
			
		for(int i=0 ; i<a.length ; i++)
		{
			int count=0;
			for(int j=i ; j<a.length ; j++)
			{
				if(a[i]==a[j])
				{
					count++;
				}			
			}
			   if(count==2)
			   {
				System.out.print(a[i] );
			   }
			   System.out.print(" ");
		}	
	}
}
