package String_Programs;

import java.util.LinkedHashSet;

public class RemoveDuplicates {

	public static void main(String[] args) {
	
		String name="aarati";
		
		LinkedHashSet set=new LinkedHashSet();
		
		for(int i=0 ; i<name.length() ; i++)
		{
			set.add(name.charAt(i));
		}
			System.out.println(set);
	}
}
