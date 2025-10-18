package streams;

import java.util.Arrays;
import java.util.List;

public class distinctnumbers {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(98,12,34,34,97,98,34);
		numbers.stream()
		.distinct()
		.forEach(System.out::println);
	}

}
