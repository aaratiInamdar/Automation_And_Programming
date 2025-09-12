package Training_HOMEWORK;

import java.util.LinkedHashSet;


public class Remove_Duplicates_FromString {

	public static void main(String[] args) {
		
		String s="mumbai is big";
	LinkedHashSet set=new LinkedHashSet();
		
		for(int i=0 ; i<s.length() ; i++)
		{
			set.add(s.charAt(i));
		}
			System.out.println(set);
	}
}
