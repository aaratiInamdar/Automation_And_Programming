package Training_HOMEWORK;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Unique_Char_FromString {

	public static void main(String[] args) {
		String s = "aarati";
		Map<Character, Integer> map = new LinkedHashMap();

		for (int i = 0; i < s.length(); i++) {
			if (map.containsKey(s.charAt(i))) {
				map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
			} else {
				map.put(s.charAt(i), 1);
			}
		}
		for (Entry<Character, Integer> m : map.entrySet()) {
			if (m.getValue() < 2) {
				System.out.print(m.getKey());
			}
		}
	}
}
