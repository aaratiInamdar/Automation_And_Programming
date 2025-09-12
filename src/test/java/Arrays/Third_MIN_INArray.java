package Arrays;

public class Third_MIN_INArray {

	public static void main(String[] args) {
		
		int[] a= {4,9,4,-2,6,10};
		int fMIN=Integer.MAX_VALUE;
		int sMIN=Integer.MAX_VALUE;
		int tMIN=Integer.MAX_VALUE;
		
		for(int i=0 ; i<a.length ; i++)
		{
			if(fMIN>a[i])
			{
				tMIN = sMIN;
				sMIN = fMIN;
				fMIN = a[i];
			}
			else if(sMIN>a[i] && a[i] !=fMIN)
			{
				tMIN = sMIN;
				sMIN = a[i];
			}
			else if(tMIN> a[i] && a[i] !=fMIN  )
				tMIN=a[i];
		}
		System.out.println(fMIN);
		System.out.println(sMIN);
		System.out.println(tMIN);
	}
}
