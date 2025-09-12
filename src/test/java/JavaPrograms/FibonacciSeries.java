package JavaPrograms;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n=10;
		int first=0 , second=1;
		System.out.println(first);
		for(int i=0 ; i<=n-2 ; i++)
		{			
			int next=first+second;
			first=second;
			second=next;	
			System.out.println( next);
		}		
	}
}
