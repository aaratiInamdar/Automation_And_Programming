package String_Programs;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class OnlyDuplicate {

	public static void main(String[] args) {
		
		

		String s ="shivansh";
		LinkedHashMap<Character, Integer> map= new LinkedHashMap();
		
		for (int i=0 ; i<s.length() ; i++)
		{
			char ch=s.charAt(i);
			if(map.containsKey(ch))
			{
				map.put(ch, map.get(ch)+1);
			}
			else {
				map.put(ch, 1);
			}
		}
		
		for(Entry<Character,Integer> hash:map.entrySet())
       {
			if(hash.getValue()>1)
			{
				System.out.println(hash.getKey());
			}
       }


	}

}
