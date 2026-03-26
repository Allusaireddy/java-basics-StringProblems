package strings;

public class StringProblems {
	
	public static void main(String[] args) {
		
//		String s1 = "JAVA";
		
		// print each character
		
//		for(int i=0;i<s1.length();i++) {
//			char c = s1.charAt(i);
//			System.out.println(c);
//		}
//		
//		System.out.println("--------------------");
//		
//		char arr[] = s1.toCharArray();		
//		for(char data : arr) {
//			System.out.println(data);
//		}
		
		
		// reverse
		
//		s1[::-1] --> python
		
//		String reverse = "";
		
//		'J'+"" ==> 'A'+"J" ==> "AJ" ==> 'V'+"AJ" ==> "VAJ" 
//		reverse = s1.charAt(0) + reverse; // 'J' + ""
//		reverse = s1.charAt(1) + reverse; // 'A' + "J"
		
//		for(int i=0;i<s1.length();i++) {
//			reverse = s1.charAt(i) + reverse;
//		}
//		System.out.println(reverse);
//		
//		
//		
//		StringBuffer sb = new StringBuffer(s1);
//		sb.reverse();
//		
//		System.out.println(sb);
		
		
//		
//		String sentence = "Java is a Object oriented language";
//		String word = "";
//		
//		for(int i=0;i<sentence.length();i++) {
//			char c = sentence.charAt(i);
//			
//			if(c != ' ') {
//				word += c;
//			}
//			else {
//				System.out.println(word);
//				word = "";
//			}
//		}
//		
//		System.out.println(word);
//		
//	
//		System.out.println("-------------------------");
		
		// split(" ") - String[]
		
//		String[] words = sentence.split(" ");
//		
//		for(String data : words) {
//			System.out.println(data);
//		}
		
		
		// reverse the sentence
		// reverse every word in the sentence
		
		
			// Frequency
//		String s1 = "ProgrammingP";
//		
//		for(int i=0;i<s1.length();i++) {
//			String s2 = s1.replace(s1.charAt(i)+"", "");
//			System.out.println(s1.charAt(i)+" : count : "+(s1.length()-s2.length()));
//		
//		}
	
		
		String s1 = "Java";
		
		while(s1.length() != 0) {
			String s2 = s1.replace(s1.charAt(0)+"","");
			System.out.println(s1.charAt(0)+" : count : "+(s1.length()-s2.length()));
			
			s1 = s2;
			
		}
				
		
		
		
		
		
	}

}
