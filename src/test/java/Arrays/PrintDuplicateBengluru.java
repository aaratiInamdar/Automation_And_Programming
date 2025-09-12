package Arrays;

public class PrintDuplicateBengluru {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

String s = "Welcome to Banglore welcome to testyantra";
String[] word = s.split(" ");
for(int i =0;i<word.length;i++) {
	int count=0;

	for(int j=i; j<word.length; j++) {
		
		if(word[i].equalsIgnoreCase(word[j])) {
			count++;
		}
			
	}
	if(count==2) {
		System.out.print(word[i]+" ");
		
	}
}
	}
}
