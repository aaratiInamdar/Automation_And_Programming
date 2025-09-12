package Training_HOMEWORK;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Freq_OfChar {
public static void main(String[] args) {
	
	String s="aarati";
	
	Map<Character, Integer> map=new LinkedHashMap();
	
	for(int i=0 ;i<s.length() ; i++)
	{
		if(map.containsKey(s.charAt(i)))
		{
			map.put(s.charAt(i), map.get(s.charAt(i))+1);
		}
		else {
			map.put(s.charAt(i),1);
		}
	}
	System.out.println(map);
	
	
//	second approach 
//	for(int i=0 ; i<s.length() ; i++) {
//		if(map.containsKey(s.charAt(i)))
//			{
//				map.put(s.charAt(i), map.get(s.charAt(i))+1);
//			}
//		else{
//			map.put(s.charAt(i),map.getOrDefault(s.charAt(i), 0+1));
//		}		
//	}	
//	System.out.println(map);	
	
	
//	or third approach
	
//	for (Entry<Character, Integer> m: map.entrySet()) {
//		
//		System.out.println(m.getKey()+ "===>" + m.getValue());	
//	}
	
}
}
