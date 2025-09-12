package String_Programs;

public class CompressString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="aarati";
		int count=1;
		
		for( int i=0 ; i<s.length()-1 ; i++)
		{
			if(s.charAt(i)==s.charAt(i+1))
			{
				count++;
			}
			else {
				System.out.print(s.charAt(i) + ""+ count + " ");
				count=1;
			}
		}
		System.out.print(s.charAt(s.length()-1) + ""+count+" ");
		
	}

}
