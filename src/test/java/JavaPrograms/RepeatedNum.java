package JavaPrograms;

public class RepeatedNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] numbers = {1, 2, 3, 2, 4, 5, 3, 6};

	        System.out.println("Duplicate numbers:");
	        for (int i = 0; i < numbers.length; i++) {
	        	
	        	
	            for (int j = i + 1; j < numbers.length; j++) {
	            	
	                if (numbers[i] == numbers[j]) {
	                    System.out.println(numbers[i]);
	                    
	                    break; // To avoid printing the same duplicate again
	                }
	            }
		
	       }
	}

}
