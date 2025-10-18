package regularexpressions;

import java.util.regex.*;

public class pattern1 {

	public static void main(String[] args) {
		Pattern p = Pattern.compile("[aeiou]");
		Matcher m = p.matcher("a");
		boolean result = m.matches();
		System.out.println("Vowel Present ? "+result);
	}

}
