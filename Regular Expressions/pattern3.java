package regularexpressions;

import java.util.regex.*;
import java.util.Scanner;

public class pattern3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter string : ");
		String s = sc.nextLine();
		Pattern p = Pattern.compile("[aeiou]");
		Matcher m = p.matcher(s);
		String v = "";
		int count = 0;
		for(int i=0;i<s.length();i++) {
			if(m.find()) {
				count++;
				v+=m.group();
			}
		}
		System.out.println("Count of vowels : "+count);
		System.out.println("Vowels : "+v);
	}

}
