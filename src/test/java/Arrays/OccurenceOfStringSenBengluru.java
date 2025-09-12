package Arrays;

public class OccurenceOfStringSenBengluru {

	public static void main(String[] args) {
		
		String s="welcome to bengluru welcome to test yantra";
		String[] s1=s.split(" ");
		
		for(int i=0 ; i<s1.length ; i++)
		{
			boolean repeated = false;
			for(int k=0;k<i;k++) {
				if(s1[i].equals(s1[k])) {
					repeated = true;
					break;
				}
			}			
			if(repeated) {
				continue;
				
			}
			
			int count =0;
			for(int j=i ; j<s1.length ; j++)
			{
				if(s1[i].equalsIgnoreCase(s1[j]))
				{
					count++;
				}				
			}
			System.out.println("occurence of word" +" "+s1[i] + count);
		}
	}
}
