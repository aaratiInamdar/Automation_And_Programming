package JavaPrograms;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class StringRepeatedFruits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	List<String> fruits= Arrays.asList("banana" , "apple", "straberry" , "apple", "banana", "apple" ,"straberry", "mango" );
	
	
	System.out.println("banana :" + Collections.frequency(fruits, "banana"));
	System.out.println("apple :" + Collections.frequency(fruits, "apple"));
	System.out.println("straberry :" + Collections.frequency(fruits, "straberry"));
	System.out.println("mango :" + Collections.frequency(fruits, "mango"));		
	
	}
}
