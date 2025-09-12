package Task;

public class Demo {

	public static void main(String[] args) {
		String s="MalayalaM";
		int length=s.length()-1;
		  boolean local=true;
		for(int i=0 ; i<s.length()/2 ; i++)
		{			
			if(s.charAt(i)==s.charAt(length))
			{
				length--;
			}
			else
			{
				local=false;
				break;
			}			
		}
		if(local)
			System.out.println("yes its pallindrome");
		else
			System.out.println("no its not pallindrome");
	}
}
