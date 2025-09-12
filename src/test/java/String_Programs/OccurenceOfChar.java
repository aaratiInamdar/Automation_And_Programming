package String_Programs;

import java.util.LinkedHashMap;

public class OccurenceOfChar {

	public static void main(String[] args) {
		String name = "aarati";
		LinkedHashMap<Character, Integer> map = new LinkedHashMap();

		for (int i = 0; i < name.length(); i++) {
			char ch = name.charAt(i);

			if (map.containsKey(ch)) {

				map.put(ch, map.get(ch) + 1);
			} else {
				map.put(ch, 1);
			}
		}
		System.out.println(map);

	}

}
