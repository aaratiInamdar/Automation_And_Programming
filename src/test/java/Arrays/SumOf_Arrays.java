package Arrays;

public class SumOf_Arrays {

	public static void main(String[] args) {
		
		int[] a1= {2,3,4,5,6,22};
		int[] a2= {1,2,5,6,8};
		int[] sum=new int[a1.length];
		
		 for (int i = 0; i < a1.length; i++) {
	            sum[i] = a1[i] + a2[i];
	        }
		 
		 System.out.print("Sum of the two arrays: ");
	        for (int val : sum) {
	            System.out.print(val + " ");
	        }
	}
}
