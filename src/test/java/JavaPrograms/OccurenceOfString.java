package JavaPrograms;

import java.util.LinkedHashMap;

public class OccurenceOfString {	
	public static void main(String[] args) {
		
		String data="aarati";
		LinkedHashMap<Character, Integer> hash=new LinkedHashMap<Character,Integer >();
		for (int i=0 ; i<data.length() ; i++)
		{
			char character = data.charAt(i);
			if(hash.containsKey(character))
					{
				hash.put(character,hash.get(character)+1);
		}
		else
		{
			hash.put(character, 1);
		}
//System.out.println(hash);
	}	
		for ( Character c: hash.keySet())
		{
//			System.out.println("character " + c + ":"+ " occurence" +" "+ hash.get(c) );
			System.out.print(c + "" +hash.get(c));
		}
}
}
