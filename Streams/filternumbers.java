package streams;

import java.util.Arrays;
import java.util.List;

public class filternumbers {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Pardeep","Marshall","Jeeva","Asfa");
		names.stream()
		.filter(name->name.startsWith("J"))
		.forEach(System.out::println);
	}

}
