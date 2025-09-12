package Training_HOMEWORK;

public class PrintEvenNum_InArray {

	public static void main(String[] args) {
		int[] array= {1,3,5,8,9,40,10,2,4};
		for(int i=0 ; i<array.length ; i++)
		{
			if(array[i]%2==0)
			{
				System.out.println(array[i]);
			}
		}
	}
}
