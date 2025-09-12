package Training_HOMEWORK;

public class FindOut_TargetEle_INArray {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,56,78,2};
		int target=0;
		boolean flag=false;
		for(int i=0 ; i<arr.length ; i++)
		{
			if(arr[i]==target)
			{
				
				flag=true;
				break;
			}
		}
		
		if(flag==true) {
			System.out.println("target element is present :" + target);
		}
		else {
			System.out.println("target element is not found "+target);
		}
	}
}
