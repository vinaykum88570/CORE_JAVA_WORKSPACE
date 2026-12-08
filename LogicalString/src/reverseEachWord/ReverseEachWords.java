package reverseEachWord;

public class ReverseEachWords {

	 public static void main(String[] args) {

	        String str = "Java is easy";

	        // Split string into individual words
	        String[] words = str.split(" ");

	        String result = "";

	        // Iterate through each word
	        for (int i = 0; i < words.length; i++) {

	            String reverse = "";

	            // Reverse individual word
	            for (int j = words[i].length() - 1; j >= 0; j--) {

	                reverse = reverse + words[i].charAt(j);
	            }

	            // Add reversed word to result
	            result = result + reverse + " ";
	        }

	        System.out.println(result.trim());
	    }
}
