package JavaPrograms;

import java.util.HashSet;

public class FirstDuplicateNum {

	public static void main(String[] args) {	
		int[] list= {1,3,3,5,8,9,2,5,1};
		
//		HashSet<Integer> set=new HashSet<Integer>();5
//		for (Integer element : list) {
//			
//			if(set.contains(element))
//			{
//				System.out.println(element);
//				return;5
//			}
//			else
//			{
//				set.add(element);
//			}
//		}
				
		
//    alternative way 		
		 for (int i = 0; i < list.length; i++) {
	        	
	        	
	            for (int j = i + 1; j < list.length; j++) {
	            	
	                if (list[i] == list[j]) {
	                    System.out.println(list[i]);
	                    
	                    break; // To avoid printing the same duplicate again
	                }
	                else {
	                	i++;
	                
	                }
	            }
		 }	 
		 
	}

}
