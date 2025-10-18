package streams;

import java.util.Arrays;
import java.util.List;

public class filterstrings {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10,78,56,23,45,67,98,12);
		numbers.stream()
		.filter(num->num>30)
		.forEach(System.out::println);
	}

}
