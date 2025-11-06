package training;

public class trainingFile {

	public static void main(String[] args) {
	/*
	 * String str1 = "Hello World"; String str2 = new
	 * StringBuilder(str1).reverse().toString();
	 * System.out.println("This is the reversed code: " + str2);
	 */

	// convert string to array
//		String[] splitArry = str1.split(" ");

//		print string[]
//		System.out.println(splitArry[0]); // or

	/*
	 * for(String a:splitArry) { System.out.println(a);
	 * 
	 * }
	 */
	/*
	 * for(int i = 0; i <= splitArry.length-1; i++) {
	 * System.out.println(splitArry[i]); }
	 */

//		Print string in reverse  order

	
	  String original = "Hello World";
	  String reversed = ""; 
	  for(int i = original.length() -1; i >= 0; i--) {
		  reversed += original.charAt(i); }
	  
	  System.out.println(reversed);
	  
	  }
	 
	  
	  
	 /* public static void main(String[] args) {
	  *  String original = "Hello World";
	 * String reversed = "";
	 * 
	 * for (int i = original.length() - 1; i >= 0; i--) { reversed +=
	 * original.charAt(i); }
	 * 
	 * System.out.println("Reversed: " + reversed);
	 * 
	 * }
	 */

}
