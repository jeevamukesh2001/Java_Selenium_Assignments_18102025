package regularexpressions;

import java.util.regex.*;

public class pattern2 {

	public static void main(String[] args) {
		Pattern p = Pattern.compile("c.t");
		Matcher m = p.matcher("cat");
		boolean result = m.matches();
		System.out.println("Found "+result);
	}

}
