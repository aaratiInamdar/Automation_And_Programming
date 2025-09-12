package Arrays;

public class Merge_Integer_Arrays {

	public static void main(String[] args) {
		int[] a= {3,4,5,6,8};
		int[] b= {2,4,7,8,23,67,89};
		int[] c=new int[0];
		if(a.length>b.length)
		{
			c=new int[a.length];
		}
		else {
			c=new int[b.length];
		}
		
		for(int i=0 ; i<c.length ; i++)
		{
			if(i<a.length && i<b.length)
			{
				c[i]=a[i]+b[i];
			}
			else if(i<a.length)
			{
				c[i]=a[i];
			}
			else if(i < b.length) {
				c[i]=b[i];
			}	
			System.out.print( c[i] + " ");
		}
		
	}
}
