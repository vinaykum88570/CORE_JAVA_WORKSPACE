package dec2026;

public class CountVowel {
	
	public static void countVowel(String s) {
		int vowel=0;
		int consonant=0;
		
		for(int i=0;i<s.length();i++) {
			char c = s.charAt(i);
			
			if(c=='a'|| c=='e'|| c=='i'|| c=='o' || c=='u') {
				vowel++;
			}else {
				consonant++;
			}
		}
		System.out.println("Vowel "+ vowel +"  Consonants " +consonant);
	}
	
	public static void countWord(String s) {
		int count=0;
		for(int i=0;i<s.length();i++) {
			count++;
		}
		
		System.out.println("Count ="+ count);
	}

	public static void main(String[] args) {
	
		String s = "Hello";
//		countVowel(s);
		countWord(s);
	}

}
